package com.mercaenvios.tracking.shipping.entity;

import java.time.LocalDateTime;
import java.util.List;

public record Shipping(String id, List<Checkpoint> checkpoints, LocalDateTime createdAt) {
}
