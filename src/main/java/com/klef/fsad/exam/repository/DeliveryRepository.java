package com.klef.fsad.exam.repository;

import com.klef.fsad.exam.model.Delivery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeliveryRepository extends JpaRepository<Delivery, Long> {
    // JpaRepository provides built-in methods:
    // save(entity)       -> used for Add Delivery (POST)
    // deleteById(id)     -> used for Delete Delivery (DELETE)
    // findById(id)       -> find by delivery ID
    // findAll()          -> get all deliveries
    // existsById(id)     -> check existence before delete
}
