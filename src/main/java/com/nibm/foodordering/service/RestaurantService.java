package com.nibm.foodordering.service;

import com.nibm.foodordering.model.Restaurant;
import com.nibm.foodordering.model.User;
import com.nibm.foodordering.repository.RestaurantRepository;
import com.nibm.foodordering.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;
    private final UserRepository userRepository;

    public RestaurantService(RestaurantRepository restaurantRepository,
                             UserRepository userRepository) {
        this.restaurantRepository = restaurantRepository;
        this.userRepository = userRepository;
    }

    public Restaurant createRestaurant(Restaurant restaurant, Long ownerId) {
        User owner = userRepository.findById(ownerId)
                .orElseThrow(() -> new RuntimeException("Restaurant owner not found"));

        if (!owner.getRole().equals("RESTAURANT_OWNER")) {
            throw new RuntimeException("Selected user is not a restaurant owner");
        }

        restaurant.setOwner(owner);
        return restaurantRepository.save(restaurant);
    }

    public List<Restaurant> getAllRestaurants() {
        return restaurantRepository.findAll();
    }

    public List<Restaurant> getRestaurantsByOwner(Long ownerId) {
        return restaurantRepository.findByOwnerId(ownerId);
    }

    public Restaurant getRestaurantById(Long id) {
        return restaurantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));
    }

    public Restaurant updateRestaurant(Long id, Restaurant restaurantDetails, Long ownerId) {
        Restaurant restaurant = getRestaurantById(id);

        User owner = userRepository.findById(ownerId)
                .orElseThrow(() -> new RuntimeException("Restaurant owner not found"));

        if (!owner.getRole().equals("RESTAURANT_OWNER")) {
            throw new RuntimeException("Selected user is not a restaurant owner");
        }

        restaurant.setName(restaurantDetails.getName());
        restaurant.setAddress(restaurantDetails.getAddress());
        restaurant.setPhone(restaurantDetails.getPhone());
        restaurant.setStatus(restaurantDetails.getStatus());
        restaurant.setOwner(owner);

        return restaurantRepository.save(restaurant);
    }

    public void deleteRestaurant(Long id) {
        Restaurant restaurant = getRestaurantById(id);

        try {
            restaurantRepository.delete(restaurant);
        } catch (Exception e) {
            throw new RuntimeException("Cannot delete restaurant because it is used by menu items or orders");
        }
    }
}