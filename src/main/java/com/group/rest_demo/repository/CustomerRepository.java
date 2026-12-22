package com.group.rest_demo.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.group.rest_demo.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {

    boolean existsByEmail(String email);

    Optional<Customer> findByEmail(String email);
}