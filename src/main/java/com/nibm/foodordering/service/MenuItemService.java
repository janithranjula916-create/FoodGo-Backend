package com.nibm.foodordering.service;

import com.nibm.foodordering.model.Category;
import com.nibm.foodordering.model.MenuItem;
import com.nibm.foodordering.model.Restaurant;
import com.nibm.foodordering.repository.CategoryRepository;
import com.nibm.foodordering.repository.MenuItemRepository;
import com.nibm.foodordering.repository.RestaurantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuItemService {

    private final MenuItemRepository menuItemRepository;
    private final RestaurantRepository restaurantRepository;
    private final CategoryRepository categoryRepository;

    public MenuItemService(MenuItemRepository menuItemRepository,
                           RestaurantRepository restaurantRepository,
                           CategoryRepository categoryRepository) {
        this.menuItemRepository = menuItemRepository;
        this.restaurantRepository = restaurantRepository;
        this.categoryRepository = categoryRepository;
    }

    public MenuItem createMenuItem(MenuItem menuItem, Long restaurantId, Long categoryId) {
        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        menuItem.setRestaurant(restaurant);
        menuItem.setCategory(category);

        return menuItemRepository.save(menuItem);
    }

    public List<MenuItem> getAllMenuItems() {
        return menuItemRepository.findAll();
    }

    public List<MenuItem> getMenuItemsByRestaurant(Long restaurantId) {
        return menuItemRepository.findByRestaurantId(restaurantId);
    }

    public MenuItem getMenuItemById(Long id) {
        return menuItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Menu item not found"));
    }

    public MenuItem updateMenuItem(Long id, MenuItem menuItemDetails, Long restaurantId, Long categoryId) {
        MenuItem menuItem = getMenuItemById(id);

        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        menuItem.setName(menuItemDetails.getName());
        menuItem.setDescription(menuItemDetails.getDescription());
        menuItem.setPrice(menuItemDetails.getPrice());
        menuItem.setAvailable(menuItemDetails.isAvailable());
        menuItem.setImageUrl(menuItemDetails.getImageUrl());

        menuItem.setRestaurant(restaurant);
        menuItem.setCategory(category);

        return menuItemRepository.save(menuItem);
    }

    public void deleteMenuItem(Long id) {
        MenuItem menuItem = getMenuItemById(id);

        try {
            menuItemRepository.delete(menuItem);
        } catch (Exception e) {
            throw new RuntimeException("Cannot delete menu item because it is used by orders");
        }
    }
}