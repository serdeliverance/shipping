package com.mercaenvios.tracking.shipping;

import io.javalin.Javalin;

public class ShippingApplication {

    static void main(String[] args) {
        Javalin app = Javalin.create(config -> {
            config.routes.get("/healthcheck", ctx -> ctx.result("up"));
        }).start(8080);
    }

}
