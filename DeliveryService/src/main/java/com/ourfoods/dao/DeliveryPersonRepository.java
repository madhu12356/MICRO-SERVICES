package com.ourfoods.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ourfoods.models.DeliveryPerson;

public interface DeliveryPersonRepository extends JpaRepository<DeliveryPerson, Long> {
}
