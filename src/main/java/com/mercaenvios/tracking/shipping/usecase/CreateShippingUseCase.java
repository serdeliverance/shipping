package com.mercaenvios.tracking.shipping.usecase;

import com.mercaenvios.tracking.shipping.entity.Shipping;

import java.time.LocalDateTime;

interface CreateShippingUseCase {
    Shipping createShipping(String user, LocalDateTime createdAt);
}
