package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Delivery;
import com.klef.fsad.exam.repository.DeliveryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeliveryServiceImpl implements DeliveryService {

    @Autowired
    private DeliveryRepository deliveryRepository;

    // Add Delivery - POST
    @Override
    public String addDelivery(Delivery delivery) {
        // Validate that Delivery ID is provided manually and is not null
        if (delivery.getDeliveryId() == null) {
            return "Delivery ID must be provided manually and cannot be null!";
        }

        // Check if Delivery ID already exists
        if (deliveryRepository.existsById(delivery.getDeliveryId())) {
            return "Delivery with ID " + delivery.getDeliveryId() + " already exists!";
        }

        deliveryRepository.save(delivery);
        return "Delivery Added Successfully with ID: " + delivery.getDeliveryId();
    }

    // Delete Delivery - DELETE
    @Override
    public String deleteDelivery(Long deliveryId) {
        // Check if Delivery exists before deleting
        if (!deliveryRepository.existsById(deliveryId)) {
            return "Delivery with ID " + deliveryId + " not found!";
        }

        deliveryRepository.deleteById(deliveryId);
        return "Delivery Deleted Successfully with ID: " + deliveryId;
    }

}
