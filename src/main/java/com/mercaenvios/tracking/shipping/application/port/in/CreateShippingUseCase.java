package com.mercaenvios.tracking.shipping.application.port.in;

import com.mercaenvios.tracking.shipping.domain.Shipping;

import java.time.LocalDateTime;

public interface CreateShippingUseCase {
    Shipping createShipping(Long userId, String description, LocalDateTime createdAt);
}
