package com.nibm.foodordering.controller;

import com.nibm.foodordering.model.OrderItem;
import com.nibm.foodordering.service.OrderItemService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order-items")
public class OrderItemController {

    private final OrderItemService orderItemService;

    public OrderItemController(OrderItemService orderItemService) {
        this.orderItemService = orderItemService;
    }

    @PostMapping
    public OrderItem createOrderItem(
            @RequestBody OrderItem orderItem,
            @RequestParam Long orderId,
            @RequestParam Long menuItemId
    ) {
        return orderItemService.createOrderItem(orderItem, orderId, menuItemId);
    }

    @GetMapping
    public List<OrderItem> getAllOrderItems() {
        return orderItemService.getAllOrderItems();
    }

    @GetMapping("/{id}")
    public OrderItem getOrderItemById(@PathVariable Long id) {
        return orderItemService.getOrderItemById(id);
    }

    @PutMapping("/{id}")
    public OrderItem updateOrderItem(
            @PathVariable Long id,
            @RequestBody OrderItem orderItem,
            @RequestParam Long orderId,
            @RequestParam Long menuItemId
    ) {
        return orderItemService.updateOrderItem(id, orderItem, orderId, menuItemId);
    }

    @DeleteMapping("/{id}")
    public String deleteOrderItem(@PathVariable Long id) {
        orderItemService.deleteOrderItem(id);
        return "Order item deleted successfully";
    }
}