package com.mercaenvios.tracking.shipping;

import com.mercaenvios.tracking.shipping.adapter.in.web.ShippingController;
import io.javalin.Javalin;

public class ShippingApplication {

    static void main(String[] args) {
        // TODO add proper use case implementation (not null)
        ShippingController shippingController = new ShippingController(null);

        Javalin app = Javalin.create(config -> {
            config.routes.get("/healthcheck", ctx -> ctx.result("up"));
            config.routes.post("/checkpoints", shippingController::create);
        }).start(8080);
    }

}
