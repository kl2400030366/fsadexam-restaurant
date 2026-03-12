package com.klef.fsad.fsadexam.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.klef.fsad.fsadexam.model.Restaurant;
import com.klef.fsad.fsadexam.service.RestaurantService;

@RestController
@RequestMapping("/restaurant")
public class RestaurantController
{
    @Autowired
    private RestaurantService restaurantService;

    @PostMapping("/add")
    public Restaurant addRestaurant(@RequestBody Restaurant restaurant)
    {
        return restaurantService.addRestaurant(restaurant);
    }

    @GetMapping("/all")
    public List<Restaurant> getAllRestaurants()
    {
        return restaurantService.getAllRestaurants();
    }
}