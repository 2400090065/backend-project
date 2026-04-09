package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
public class DeliveryService {

    private final DeliveryRepository repository;

    @Autowired
    public DeliveryService(DeliveryRepository repository) {
        this.repository = repository;
    }

    public Delivery addDelivery(Delivery delivery) {
        if (delivery.getDeliveryId() == null) {
            throw new IllegalArgumentException("Delivery ID must be provided");
        }
        return repository.save(delivery);
    }

    public void deleteDelivery(Long id) {
        repository.deleteById(id);
    }

    public Optional<Delivery> getDelivery(Long id) {
        return repository.findById(id);
    }
}
