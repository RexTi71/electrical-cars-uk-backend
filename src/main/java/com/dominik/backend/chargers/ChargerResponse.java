package com.dominik.backend.chargers;

public record ChargerResponse(
        Long id,
        String name,
        String localization
) {
}
