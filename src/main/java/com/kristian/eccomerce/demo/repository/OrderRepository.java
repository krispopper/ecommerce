package com.kristian.eccomerce.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kristian.eccomerce.demo.domain.entities.Order;

public interface OrderRepository extends JpaRepository<Order, Long>{

}
