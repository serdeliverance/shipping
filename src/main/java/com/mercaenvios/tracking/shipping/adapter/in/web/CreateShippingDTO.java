package com.mercaenvios.tracking.shipping.adapter.in.web;

import java.time.LocalDateTime;

public record CreateShippingDTO(Long userId, String description, LocalDateTime date) {
}
