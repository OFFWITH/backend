package com.offwith.backend.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

public record AnalysisResponse(
        String analysisId,
        String analysisType,
        int memberCount,
        List<MemberResponse> members,

        @JsonInclude(JsonInclude.Include.ALWAYS)
        OverallCompatibilityResponse overall,

        int totalScore,
        String summary,
        String totalBadge,
        String caution,
        String tip
) {
}