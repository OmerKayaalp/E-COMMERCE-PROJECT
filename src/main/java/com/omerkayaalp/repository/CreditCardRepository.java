package com.omerkayaalp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.omerkayaalp.model.CreditCard;

@Repository
public interface CreditCardRepository extends JpaRepository<CreditCard , Long>{

}
