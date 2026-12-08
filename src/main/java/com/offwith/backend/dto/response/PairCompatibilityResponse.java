package com.offwith.backend.dto.response;

import java.util.List;

public record PairCompatibilityResponse(
        int pairId,
        List<Integer> memberIds,
        String description,
        String badge
) {
}