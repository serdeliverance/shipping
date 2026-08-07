package com.mercaenvios.tracking.shipping.adapter.in.web;

import com.mercaenvios.tracking.shipping.usecase.CreateCheckpointUseCase;
import io.javalin.http.Context;

// TODO add functional test once the functionality is implemented
public class ShippingController {

    private final CreateCheckpointUseCase createCheckpointUseCase;

    public ShippingController(CreateCheckpointUseCase createCheckpointUseCase) {
        this.createCheckpointUseCase = createCheckpointUseCase;
    }

    public void create(Context ctx) {
        // TODO handle validation error
        var createShippingDTO = ctx.bodyValidator(CreateShippingDTO.class)
                // TODO improve this validation
                .check(dto ->  dto.userId() > 0, "user_id is negative")
                // TODO are more validations
                .get();
        // TODO handle business logic error
        String shippingId = createCheckpointUseCase.createCheckpoint(createShippingDTO.userId(), createShippingDTO.description(), createShippingDTO.date());
        var response = new CreateShippingResponseDTO(shippingId);
        ctx.json(response);
        ctx.status(201);
    }
}
