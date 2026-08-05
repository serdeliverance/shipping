package com.mercaenvios.tracking.shipping.usecase;

import com.mercaenvios.tracking.shipping.entity.Shipping;

import java.util.Optional;

interface GetShippingUseCase {
    Optional<Shipping> getShippingById(String id);
}
