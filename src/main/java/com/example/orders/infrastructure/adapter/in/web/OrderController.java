package com.example.orders.infrastructure.adapter.in.web;

import com.example.orders.domain.model.Order;
import com.example.orders.domain.port.in.ConfirmOrderUseCase;
import com.example.orders.domain.port.in.CreateOrderUseCase;
import com.example.orders.domain.port.in.GetOrderUseCase;
import com.example.orders.infrastructure.adapter.in.web.dto.CreateOrderRequest;
import com.example.orders.infrastructure.adapter.in.web.dto.OrderResponse;
import com.example.orders.infrastructure.adapter.in.web.mapper.OrderWebMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/orders")
@Validated
public class OrderController {
    
    private final CreateOrderUseCase createOrderUseCase;
    private final ConfirmOrderUseCase confirmOrderUseCase;
    private final GetOrderUseCase getOrderUseCase;
    private final OrderWebMapper mapper;
    
    public OrderController(CreateOrderUseCase createOrderUseCase,
                          ConfirmOrderUseCase confirmOrderUseCase,
                          GetOrderUseCase getOrderUseCase,
                          OrderWebMapper mapper) {
        this.createOrderUseCase = createOrderUseCase;
        this.confirmOrderUseCase = confirmOrderUseCase;
        this.getOrderUseCase = getOrderUseCase;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@Valid @RequestBody CreateOrderRequest request) {
        CreateOrderUseCase.CreateOrderCommand command = new CreateOrderUseCase.CreateOrderCommand(
            request.customerId(),
            mapper.toDomainItems(request.items())
        );
        
        Order order = createOrderUseCase.createOrder(command);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(mapper.toResponse(order));
    }

    @PostMapping("/{orderId}/confirm")
    public ResponseEntity<OrderResponse> confirmOrder(@PathVariable String orderId) {
        ConfirmOrderUseCase.ConfirmOrderCommand command = new ConfirmOrderUseCase.ConfirmOrderCommand(orderId);
        Order order = confirmOrderUseCase.confirmOrder(command);
        return ResponseEntity.ok(mapper.toResponse(order));
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<OrderResponse> getOrder(@PathVariable String orderId) {
        GetOrderUseCase.GetOrderQuery query = new GetOrderUseCase.GetOrderQuery(orderId);
        return getOrderUseCase.getOrder(query)
                .map(mapper::toResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<OrderResponse>> getAllOrders(
            @RequestParam(required = false) String customerId) {
        GetOrderUseCase.GetAllOrdersQuery query = new GetOrderUseCase.GetAllOrdersQuery(Optional.ofNullable(customerId));
        List<Order> orders = getOrderUseCase.getAllOrders(query);
        List<OrderResponse> responses = orders.stream()
                .map(mapper::toResponse)
                .toList();
        return ResponseEntity.ok(responses);
    }
}