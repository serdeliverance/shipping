package com.mercaenvios.tracking.shipping.adapter.in.web;

import com.mercaenvios.tracking.shipping.usecase.CreateCheckpointUseCase;
import io.javalin.http.Context;

public class ShippingController {

    private final CreateCheckpointUseCase createCheckpointUseCase;

    public ShippingController(CreateCheckpointUseCase createCheckpointUseCase) {
        this.createCheckpointUseCase = createCheckpointUseCase;
    }

    public void create(Context ctx) {
        // TODO implement
        ctx.result("created!");
    }
}
