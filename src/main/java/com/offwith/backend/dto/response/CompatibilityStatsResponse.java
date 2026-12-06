package com.offwith.backend.dto.response;

public record CompatibilityStatsResponse(

        int offlineEnergy,
        int spendingPower,
        int fanExpression,
        int mentalDefense,
        int informationPower

) {
}