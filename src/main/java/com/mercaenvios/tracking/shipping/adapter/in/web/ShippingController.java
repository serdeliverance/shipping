package com.mercaenvios.tracking.shipping.adapter.in.web;

import com.mercaenvios.tracking.shipping.domain.Shipping;
import com.mercaenvios.tracking.shipping.application.port.in.CreateShippingUseCase;
import io.javalin.http.Context;

// TODO add functional test once the functionality is implemented
public class ShippingController {

    private final CreateShippingUseCase createShippingUseCase;

    public ShippingController(CreateShippingUseCase createShippingUseCase) {
        this.createShippingUseCase = createShippingUseCase;
    }

    public void create(Context ctx) {
        // TODO handle validation error
        var createShippingDTO = ctx.bodyValidator(CreateShippingDTO.class)
                // TODO improve this validation
                .check(dto ->  dto.userId() > 0, "user_id is negative")
                // TODO are more validations
                .get();
        // TODO handle business logic error
        Shipping shipping = createShippingUseCase.createShipping(createShippingDTO.userId(), createShippingDTO.description(), createShippingDTO.date());
        var response = new CreateShippingResponseDTO(shipping.id());
        ctx.json(response);
        ctx.status(201);
    }
}
