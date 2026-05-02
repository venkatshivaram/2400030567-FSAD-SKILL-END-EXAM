package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.model.Delivery;
import com.klef.fsad.exam.service.DeliveryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/delivery")
public class DeliveryController {

    @Autowired
    private DeliveryService deliveryService;

    // ─────────────────────────────────────────────
    // POST: Add Delivery
    // URL: POST http://localhost:8080/delivery/add
    // Body: JSON with delivery details
    // ─────────────────────────────────────────────
    @PostMapping("/add")
    public ResponseEntity<String> addDelivery(@RequestBody Delivery delivery) {
        String response = deliveryService.addDelivery(delivery);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // ─────────────────────────────────────────────
    // DELETE: Delete Delivery by ID
    // URL: DELETE http://localhost:8080/delivery/delete/{id}
    // ─────────────────────────────────────────────
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteDelivery(@PathVariable Long id) {
        String response = deliveryService.deleteDelivery(id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}
