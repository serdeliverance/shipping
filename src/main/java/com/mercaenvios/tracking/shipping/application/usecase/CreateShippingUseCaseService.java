package com.mercaenvios.tracking.shipping.application.usecase;

import com.mercaenvios.tracking.shipping.application.port.in.CreateShippingUseCase;
import com.mercaenvios.tracking.shipping.application.port.out.ShippingRepository;
import com.mercaenvios.tracking.shipping.domain.Shipping;

import java.time.LocalDateTime;
import java.util.UUID;

public class CreateShippingUseCaseService implements CreateShippingUseCase {

    private final ShippingRepository shippingRepository;

    public CreateShippingUseCaseService(ShippingRepository shippingRepository) {
        this.shippingRepository = shippingRepository;
    }

    @Override
    public Shipping createShipping(Long userId, String description, LocalDateTime createdAt) {
        String id = UUID.randomUUID().toString();
        shippingRepository.save(id, userId, description, createdAt);
        return new Shipping(id, description, null, createdAt);
    }
}
