package com.mercaenvios.tracking.shipping.application.port.in;

import com.mercaenvios.tracking.shipping.domain.Shipping;

import java.util.Optional;

interface GetShippingUseCase {
    Optional<Shipping> getShippingById(String id);
}
