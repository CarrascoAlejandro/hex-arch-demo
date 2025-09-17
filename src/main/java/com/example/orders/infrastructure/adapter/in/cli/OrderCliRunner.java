package com.example.orders.infrastructure.adapter.in.cli;

import com.example.orders.domain.model.Order;
import com.example.orders.domain.model.OrderItem;
import com.example.orders.domain.port.in.ConfirmOrderUseCase;
import com.example.orders.domain.port.in.CreateOrderUseCase;
import com.example.orders.domain.port.in.GetOrderUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Component
public class OrderCliRunner implements CommandLineRunner {
    
    private static final Logger logger = LoggerFactory.getLogger(OrderCliRunner.class);
    
    private final CreateOrderUseCase createOrderUseCase;
    private final ConfirmOrderUseCase confirmOrderUseCase;
    private final GetOrderUseCase getOrderUseCase;
    
    public OrderCliRunner(CreateOrderUseCase createOrderUseCase,
                         ConfirmOrderUseCase confirmOrderUseCase,
                         GetOrderUseCase getOrderUseCase) {
        this.createOrderUseCase = createOrderUseCase;
        this.confirmOrderUseCase = confirmOrderUseCase;
        this.getOrderUseCase = getOrderUseCase;
    }

    @Override
    public void run(String... args) {
        logger.info("🚀 Running Hexagonal Orders Application Demo...");
        
        try {
            // Create sample order
            List<OrderItem> items = List.of(
                new OrderItem("product-1", "Laptop", new BigDecimal("999.99"), 1),
                new OrderItem("product-2", "Mouse", new BigDecimal("29.99"), 2)
            );
            
            CreateOrderUseCase.CreateOrderCommand createCommand = 
                new CreateOrderUseCase.CreateOrderCommand("customer-123", items);
            Order createdOrder = createOrderUseCase.createOrder(createCommand);
            
            logger.info("✅ Created order: {} with total amount: ${}", 
                       createdOrder.getId(), createdOrder.getTotalAmount());
            
            // Get the order
            GetOrderUseCase.GetOrderQuery getQuery = 
                new GetOrderUseCase.GetOrderQuery(createdOrder.getId());
            Optional<Order> retrievedOrder = getOrderUseCase.getOrder(getQuery);
            
            if (retrievedOrder.isPresent()) {
                logger.info("📋 Retrieved order: {} with status: {}", 
                           retrievedOrder.get().getId(), retrievedOrder.get().getStatus());
            }
            
            // Confirm the order
            ConfirmOrderUseCase.ConfirmOrderCommand confirmCommand = 
                new ConfirmOrderUseCase.ConfirmOrderCommand(createdOrder.getId());
            Order confirmedOrder = confirmOrderUseCase.confirmOrder(confirmCommand);
            
            logger.info("✅ Confirmed order: {} with status: {}", 
                       confirmedOrder.getId(), confirmedOrder.getStatus());
            
            // Get all orders
            GetOrderUseCase.GetAllOrdersQuery getAllQuery = 
                new GetOrderUseCase.GetAllOrdersQuery(Optional.empty());
            List<Order> allOrders = getOrderUseCase.getAllOrders(getAllQuery);
            
            logger.info("📋 Total orders in system: {}", allOrders.size());
            
        } catch (Exception e) {
            logger.error("❌ Error during demo execution", e);
        }
        
        logger.info("🎯 Demo completed! You can now test the REST API at http://localhost:8080/api/orders");
    }
}