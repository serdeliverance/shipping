package com.mercaenvios.tracking.shipping.domain;

import java.time.LocalDateTime;
import java.util.List;

public record Shipping(String id, String description, List<Checkpoint> checkpoints, LocalDateTime createdAt) {
}
