package com.example.orders.domain.service;

import com.example.orders.domain.exception.InvalidOrderStateException;
import com.example.orders.domain.exception.OrderNotFoundException;
import com.example.orders.domain.exception.PaymentProcessingException;
import com.example.orders.domain.model.Order;
import com.example.orders.domain.model.OrderStatus;
import com.example.orders.domain.port.in.ConfirmOrderUseCase;
import com.example.orders.domain.port.in.CreateOrderUseCase;
import com.example.orders.domain.port.in.GetOrderUseCase;
import com.example.orders.domain.port.out.NotificationService;
import com.example.orders.domain.port.out.OrderRepository;
import com.example.orders.domain.port.out.PaymentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
public class OrderService implements CreateOrderUseCase, ConfirmOrderUseCase, GetOrderUseCase {
    
    private final OrderRepository orderRepository;
    private final NotificationService notificationService;
    private final PaymentService paymentService;
    
    public OrderService(OrderRepository orderRepository,
                       NotificationService notificationService,
                       PaymentService paymentService) {
        this.orderRepository = orderRepository;
        this.notificationService = notificationService;
        this.paymentService = paymentService;
    }

    @Override
    public Order createOrder(CreateOrderCommand command) {
        String orderId = generateOrderId();
        Order order = new Order(orderId, command.customerId(), command.items());
        return orderRepository.save(order);
    }

    @Override
    public Order confirmOrder(ConfirmOrderCommand command) {
        Order order = orderRepository.findById(command.orderId())
                .orElseThrow(() -> new OrderNotFoundException(command.orderId()));

        if (!order.canBeConfirmed()) {
            throw new InvalidOrderStateException(
                "Order " + order.getId() + " cannot be confirmed. Current status: " + order.getStatus());
        }

        // Process payment
        boolean paymentSuccessful = paymentService.processPayment(
                order.getId(), 
                order.getTotalAmount()
        );
        
        if (!paymentSuccessful) {
            throw new PaymentProcessingException(order.getId());
        }

        Order confirmedOrder = order.withStatus(OrderStatus.CONFIRMED);
        Order savedOrder = orderRepository.save(confirmedOrder);
        
        // Send notification asynchronously
        notificationService.sendOrderConfirmation(savedOrder);
        
        return savedOrder;
    }

    @Override
    public Optional<Order> getOrder(GetOrderQuery query) {
        return orderRepository.findById(query.orderId());
    }

    @Override
    public List<Order> getAllOrders(GetAllOrdersQuery query) {
        return query.customerId()
                .map(orderRepository::findByCustomerId)
                .orElseGet(orderRepository::findAll);
    }

    private String generateOrderId() {
        return "order-" + System.currentTimeMillis() + "-" + 
               UUID.randomUUID().toString().substring(0, 8);
    }
}