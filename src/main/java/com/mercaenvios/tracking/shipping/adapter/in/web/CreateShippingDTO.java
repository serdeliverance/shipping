package com.mercaenvios.tracking.shipping.adapter.in.web;

import java.time.LocalDateTime;

public record CreateShippingDTO(Integer userId, String description, LocalDateTime date) {
}
