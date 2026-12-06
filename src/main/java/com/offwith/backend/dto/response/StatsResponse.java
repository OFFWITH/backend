package com.offwith.backend.dto.response;

public record StatsResponse(

        StatResponse offlineEnergy,
        StatResponse spendingPower,
        StatResponse fanExpression,
        StatResponse mentalDefense,
        StatResponse informationPower

) {
}