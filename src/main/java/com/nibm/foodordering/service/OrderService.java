package com.nibm.foodordering.service;

import com.nibm.foodordering.model.MenuItem;
import com.nibm.foodordering.model.Order;
import com.nibm.foodordering.model.OrderItem;
import com.nibm.foodordering.model.Restaurant;
import com.nibm.foodordering.model.User;
import com.nibm.foodordering.repository.MenuItemRepository;
import com.nibm.foodordering.repository.OrderRepository;
import com.nibm.foodordering.repository.RestaurantRepository;
import com.nibm.foodordering.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private static final double DELIVERY_FEE = 300.0;

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final RestaurantRepository restaurantRepository;
    private final MenuItemRepository menuItemRepository;

    public OrderService(OrderRepository orderRepository,
                        UserRepository userRepository,
                        RestaurantRepository restaurantRepository,
                        MenuItemRepository menuItemRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.restaurantRepository = restaurantRepository;
        this.menuItemRepository = menuItemRepository;
    }

    public Order createOrder(Long customerId,
                             Long restaurantId,
                             String paymentMethod,
                             List<OrderItem> orderItemsRequest) {

        User customer = userRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        if (!customer.getRole().equals("CUSTOMER")) {
            throw new RuntimeException("Only CUSTOMER users can place orders");
        }

        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        if (!restaurant.getStatus().equals("OPEN")) {
            throw new RuntimeException("Restaurant is currently closed");
        }

        if (orderItemsRequest == null || orderItemsRequest.isEmpty()) {
            throw new RuntimeException("Order items cannot be empty");
        }

        if (paymentMethod == null || paymentMethod.isBlank()) {
            paymentMethod = "ONLINE";
        }

        if (!paymentMethod.equals("ONLINE") && !paymentMethod.equals("COD")) {
            throw new RuntimeException("Invalid payment method");
        }

        Order order = new Order();
        order.setCustomer(customer);
        order.setRestaurant(restaurant);
        order.setOrderStatus("PENDING");
        order.setPaymentMethod(paymentMethod);
        order.setDeliveryStatus("WAITING_FOR_RESTAURANT");
        order.setOrderDate(LocalDateTime.now());

        if (paymentMethod.equals("ONLINE")) {
            order.setPaymentStatus("PAID");
        } else {
            order.setPaymentStatus("UNPAID");
        }

        List<OrderItem> orderItems = new ArrayList<>();
        double foodAmount = 0.0;

        for (OrderItem requestItem : orderItemsRequest) {
            if (requestItem.getMenuItem() == null || requestItem.getMenuItem().getId() == null) {
                throw new RuntimeException("Menu item id is required");
            }

            MenuItem menuItem = menuItemRepository.findById(requestItem.getMenuItem().getId())
                    .orElseThrow(() -> new RuntimeException("Menu item not found"));

            if (!menuItem.isAvailable()) {
                throw new RuntimeException(menuItem.getName() + " is not available");
            }

            if (!menuItem.getRestaurant().getId().equals(restaurantId)) {
                throw new RuntimeException(menuItem.getName() + " does not belong to selected restaurant");
            }

            Integer quantity = requestItem.getQuantity();

            if (quantity == null || quantity <= 0) {
                throw new RuntimeException("Quantity must be greater than 0");
            }

            double price = menuItem.getPrice();
            double subTotal = price * quantity;

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setMenuItem(menuItem);
            orderItem.setQuantity(quantity);
            orderItem.setPrice(price);
            orderItem.setSubTotal(subTotal);

            orderItems.add(orderItem);
            foodAmount += subTotal;
        }

        double totalAmount = foodAmount + DELIVERY_FEE;

        order.setOrderItems(orderItems);
        order.setFoodAmount(foodAmount);
        order.setDeliveryFee(DELIVERY_FEE);
        order.setTotalAmount(totalAmount);

        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public List<Order> getOrdersByCustomer(Long customerId) {
        return orderRepository.findByCustomerId(customerId);
    }

    public List<Order> getOrdersByRestaurant(Long restaurantId) {
        return orderRepository.findByRestaurantId(restaurantId);
    }

    public List<Order> getOrdersByDriver(Long driverId) {
        return orderRepository.findByDriverId(driverId);
    }

    public List<Order> getAvailableDeliveries() {
        List<Order> readyOrders = orderRepository.findByOrderStatusAndDriverIsNull("READY");

        for (Order order : readyOrders) {
            if (order.getDeliveryStatus() == null || order.getDeliveryStatus().equals("WAITING_FOR_RESTAURANT")) {
                order.setDeliveryStatus("READY_FOR_PICKUP");
                orderRepository.save(order);
            }
        }

        return readyOrders;
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    public Order updateOrderStatus(Long orderId, String status) {
        Order order = getOrderById(orderId);

        if (!status.equals("PENDING")
                && !status.equals("ACCEPTED")
                && !status.equals("PREPARING")
                && !status.equals("READY")
                && !status.equals("ON_DELIVERY")
                && !status.equals("COMPLETED")
                && !status.equals("CANCELLED")) {
            throw new RuntimeException("Invalid order status");
        }

        order.setOrderStatus(status);

        if (status.equals("READY")) {
            order.setDeliveryStatus("READY_FOR_PICKUP");
        }

        if (status.equals("ON_DELIVERY")) {
            order.setDeliveryStatus("PICKED_UP");
        }

        if (status.equals("COMPLETED")) {
            order.setDeliveryStatus("DELIVERED");

            if ("COD".equals(order.getPaymentMethod())) {
                order.setPaymentStatus("PAID");
            }
        }

        if (status.equals("CANCELLED")) {
            order.setDeliveryStatus("CANCELLED");
        }

        return orderRepository.save(order);
    }

    public Order updatePaymentStatus(Long orderId, String paymentStatus) {
        Order order = getOrderById(orderId);

        if (!paymentStatus.equals("UNPAID") && !paymentStatus.equals("PAID")) {
            throw new RuntimeException("Invalid payment status");
        }

        order.setPaymentStatus(paymentStatus);

        if (paymentStatus.equals("PAID")) {
            order.setPaymentMethod("ONLINE");
        }

        return orderRepository.save(order);
    }

    public Order updatePaymentMethod(Long orderId, String paymentMethod) {
        Order order = getOrderById(orderId);

        if (!paymentMethod.equals("ONLINE") && !paymentMethod.equals("COD")) {
            throw new RuntimeException("Invalid payment method");
        }

        order.setPaymentMethod(paymentMethod);

        if (paymentMethod.equals("ONLINE")) {
            order.setPaymentStatus("PAID");
        }

        if (paymentMethod.equals("COD")) {
            order.setPaymentStatus("UNPAID");
        }

        return orderRepository.save(order);
    }

    public Order markCashOnDelivery(Long orderId) {
        Order order = getOrderById(orderId);

        if (order.getPaymentStatus().equals("PAID")) {
            throw new RuntimeException("This order is already paid");
        }

        order.setPaymentMethod("COD");
        order.setPaymentStatus("UNPAID");

        return orderRepository.save(order);
    }

    public Order assignDriver(Long orderId, Long driverId) {
        Order order = getOrderById(orderId);

        User driver = userRepository.findById(driverId)
                .orElseThrow(() -> new RuntimeException("Driver not found"));

        if (!driver.getRole().equals("DRIVER")) {
            throw new RuntimeException("Only DRIVER users can accept deliveries");
        }

        if (!order.getOrderStatus().equals("READY")) {
            throw new RuntimeException("Only READY orders can be accepted by drivers");
        }

        if (order.getDriver() != null) {
            throw new RuntimeException("This order is already assigned to a driver");
        }

        order.setDriver(driver);
        order.setDeliveryStatus("ASSIGNED_TO_DRIVER");

        return orderRepository.save(order);
    }

    public Order updateDeliveryStatus(Long orderId, String deliveryStatus) {
        Order order = getOrderById(orderId);

        if (order.getDriver() == null) {
            throw new RuntimeException("Order is not assigned to a driver");
        }

        if (!deliveryStatus.equals("ASSIGNED_TO_DRIVER")
                && !deliveryStatus.equals("PICKED_UP")
                && !deliveryStatus.equals("DELIVERED")
                && !deliveryStatus.equals("CANCELLED")) {
            throw new RuntimeException("Invalid delivery status");
        }

        order.setDeliveryStatus(deliveryStatus);

        if (deliveryStatus.equals("PICKED_UP")) {
            order.setOrderStatus("ON_DELIVERY");
        }

        if (deliveryStatus.equals("DELIVERED")) {
            order.setOrderStatus("COMPLETED");

            if ("COD".equals(order.getPaymentMethod())) {
                order.setPaymentStatus("PAID");
            }
        }

        if (deliveryStatus.equals("CANCELLED")) {
            order.setOrderStatus("CANCELLED");
        }

        return orderRepository.save(order);
    }
}