package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Delivery;

public interface DeliveryService {

    // Add a new Delivery (POST)
    String addDelivery(Delivery delivery);

    // Delete a Delivery by ID (DELETE)
    String deleteDelivery(Long deliveryId);

}
