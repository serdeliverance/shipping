package com.mercaenvios.tracking.shipping.adapter.out.repository;

import com.mercaenvios.tracking.shipping.application.port.out.ShippingRepository;
import org.jooq.Context;

import java.time.LocalDateTime;

public class PostgresShippingRepository implements ShippingRepository {

    private final Context ctx;

    public PostgresShippingRepository(Context ctx) {
        this.ctx = ctx;
    }

    @Override
    public void save(String id, Long userId, String description, LocalDateTime createdAt) {
        // TODO implement
    }
}
