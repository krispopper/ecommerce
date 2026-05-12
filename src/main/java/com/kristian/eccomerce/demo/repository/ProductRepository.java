package com.kristian.eccomerce.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kristian.eccomerce.demo.domain.entities.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>{


}
