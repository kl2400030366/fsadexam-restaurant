package com.klef.fsad.fsadexam.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klef.fsad.fsadexam.model.Restaurant;
import com.klef.fsad.fsadexam.repository.RestaurantRepository;

@Service
public class RestaurantService
{
    @Autowired
    private RestaurantRepository restaurantRepository;

    public Restaurant addRestaurant(Restaurant restaurant)
    {
        return restaurantRepository.save(restaurant);
    }

    public List<Restaurant> getAllRestaurants()
    {
        return restaurantRepository.findAll();
    }
}