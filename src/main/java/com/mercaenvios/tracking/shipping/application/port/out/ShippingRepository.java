package com.mercaenvios.tracking.shipping.application.port.out;

import java.time.LocalDateTime;

public interface ShippingRepository {
    void save(String id, Long userId, String description, LocalDateTime createdAt);
}
