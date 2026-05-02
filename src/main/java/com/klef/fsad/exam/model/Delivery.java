package com.klef.fsad.exam.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "delivery")
public class Delivery {

    @Id
    @Column(name = "delivery_id", nullable = false)
    private Long deliveryId;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "date", nullable = false)
    private LocalDate date;

    @Column(name = "status", nullable = false, length = 50)
    private String status;

    @Column(name = "address", length = 255)
    private String address;

    @Column(name = "recipient_name", length = 100)
    private String recipientName;

    @Column(name = "contact_number", length = 15)
    private String contactNumber;

    @Column(name = "weight")
    private Double weight;

    // Default Constructor
    public Delivery() {
    }

    // Parameterized Constructor
    public Delivery(Long deliveryId, String name, LocalDate date, String status,
                    String address, String recipientName, String contactNumber, Double weight) {
        this.deliveryId = deliveryId;
        this.name = name;
        this.date = date;
        this.status = status;
        this.address = address;
        this.recipientName = recipientName;
        this.contactNumber = contactNumber;
        this.weight = weight;
    }

    // Getters and Setters
    public Long getDeliveryId() {
        return deliveryId;
    }

    public void setDeliveryId(Long deliveryId) {
        this.deliveryId = deliveryId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getRecipientName() {
        return recipientName;
    }

    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public Double getWeight() {
        return weight;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }

    @Override
    public String toString() {
        return "Delivery{" +
                "deliveryId=" + deliveryId +
                ", name='" + name + '\'' +
                ", date=" + date +
                ", status='" + status + '\'' +
                ", address='" + address + '\'' +
                ", recipientName='" + recipientName + '\'' +
                ", contactNumber='" + contactNumber + '\'' +
                ", weight=" + weight +
                '}';
    }
}
