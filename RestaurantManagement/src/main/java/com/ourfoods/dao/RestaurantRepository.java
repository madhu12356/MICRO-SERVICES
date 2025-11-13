package com.ourfoods.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ourfoods.models.Restaurant;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long>{

}