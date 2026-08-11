package com.mercaenvios.tracking.shipping.application.port.in;

import java.time.LocalDateTime;

public interface CreateCheckpointUseCase {
    String createCheckpoint(Long userId, String shippingId, LocalDateTime date);
}
