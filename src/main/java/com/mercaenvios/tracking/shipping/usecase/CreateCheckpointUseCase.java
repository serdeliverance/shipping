package com.mercaenvios.tracking.shipping.usecase;

import java.time.LocalDateTime;

public interface CreateCheckpointUseCase {
    String createCheckpoint(Integer userId, String shippingId, LocalDateTime date);
}
