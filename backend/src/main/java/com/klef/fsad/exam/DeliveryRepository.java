package com.klef.fsad.exam;

import org.springframework.data.jpa.repository.JpaRepository;

public interface DeliveryRepository extends JpaRepository<Delivery, Long> {
    // standard CRUD methods available
}
