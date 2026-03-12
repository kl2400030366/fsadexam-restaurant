package com.klef.fsad.fsadexam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klef.fsad.fsadexam.model.Restaurant;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long>
{

}