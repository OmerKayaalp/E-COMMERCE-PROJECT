package com.omerkayaalp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.omerkayaalp.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

	
	
}
