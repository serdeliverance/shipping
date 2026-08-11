package com.mercaenvios.tracking.shipping.domain;

import java.time.LocalDateTime;

public record Checkpoint(String id, String shippingId, Event event, SubEvent subEvent, LocalDateTime createdAt, LocalDateTime updatedAt) {
}
