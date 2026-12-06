package com.offwith.backend.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;

public record MemberResponse(

        int memberId,
        String name,

        @JsonInclude(JsonInclude.Include.NON_NULL)
        String dayPillar,

        CharacterResponse character,
        StatsResponse stats

) {
}