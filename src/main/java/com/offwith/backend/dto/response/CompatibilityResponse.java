package com.offwith.backend.dto.response;

import java.util.List;

public record CompatibilityResponse(

        List<PairCompatibilityResponse> pairs,
        OverallCompatibilityResponse overall,
        CompatibilityStatsResponse stats,
        int totalScore,
        String summary,
        String totalBadge

) {
}