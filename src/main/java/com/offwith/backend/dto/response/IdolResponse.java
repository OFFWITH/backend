package com.offwith.backend.dto.response;

public record IdolResponse(

        int idolId,
        String name,
        String groupName,
        String gender,
        String birthDate,
        String calendarType,
        String birthTime

) {
}