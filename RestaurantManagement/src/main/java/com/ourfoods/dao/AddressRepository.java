package com.ourfoods.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ourfoods.models.Address;

public interface AddressRepository extends JpaRepository<Address, Long>{

}