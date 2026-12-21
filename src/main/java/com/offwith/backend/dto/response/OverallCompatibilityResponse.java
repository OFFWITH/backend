package com.offwith.backend.dto.response;

public record OverallCompatibilityResponse(
        String description,
        String badge,
        CompatibilityStatsResponse stats
) {
}