package com.ourfoods.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ourfoods.models.DeliveryAssignment;

public interface DeliveryAssignmentRepository extends JpaRepository<DeliveryAssignment, Long> {
	
}