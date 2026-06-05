package com.nibm.foodordering.controller;

import com.nibm.foodordering.model.Order;
import com.nibm.foodordering.model.OrderItem;
import com.nibm.foodordering.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public Order createOrder(@RequestParam Long customerId,
                             @RequestParam Long restaurantId,
                             @RequestParam(defaultValue = "ONLINE") String paymentMethod,
                             @RequestBody List<OrderItem> orderItems) {
        return orderService.createOrder(customerId, restaurantId, paymentMethod, orderItems);
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/{id}")
    public Order getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    @GetMapping("/customer/{customerId}")
    public List<Order> getOrdersByCustomer(@PathVariable Long customerId) {
        return orderService.getOrdersByCustomer(customerId);
    }

    @GetMapping("/restaurant/{restaurantId}")
    public List<Order> getOrdersByRestaurant(@PathVariable Long restaurantId) {
        return orderService.getOrdersByRestaurant(restaurantId);
    }

    @GetMapping("/driver/{driverId}")
    public List<Order> getOrdersByDriver(@PathVariable Long driverId) {
        return orderService.getOrdersByDriver(driverId);
    }

    @GetMapping("/available-deliveries")
    public List<Order> getAvailableDeliveries() {
        return orderService.getAvailableDeliveries();
    }

    @PutMapping("/{orderId}/status")
    public Order updateOrderStatus(@PathVariable Long orderId,
                                   @RequestParam String status) {
        return orderService.updateOrderStatus(orderId, status);
    }

    @PutMapping("/{orderId}/payment")
    public Order updatePaymentStatus(@PathVariable Long orderId,
                                     @RequestParam String paymentStatus) {
        return orderService.updatePaymentStatus(orderId, paymentStatus);
    }

    @PutMapping("/{orderId}/payment-method")
    public Order updatePaymentMethod(@PathVariable Long orderId,
                                     @RequestParam String paymentMethod) {
        return orderService.updatePaymentMethod(orderId, paymentMethod);
    }

    @PutMapping("/{orderId}/cash-on-delivery")
    public Order markCashOnDelivery(@PathVariable Long orderId) {
        return orderService.markCashOnDelivery(orderId);
    }

    @PutMapping("/{orderId}/assign-driver")
    public Order assignDriver(@PathVariable Long orderId,
                              @RequestParam Long driverId) {
        return orderService.assignDriver(orderId, driverId);
    }

    @PutMapping("/{orderId}/delivery-status")
    public Order updateDeliveryStatus(@PathVariable Long orderId,
                                      @RequestParam String deliveryStatus) {
        return orderService.updateDeliveryStatus(orderId, deliveryStatus);
    }
}