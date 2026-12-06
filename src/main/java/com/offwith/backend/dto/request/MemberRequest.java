package com.offwith.backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record MemberRequest(

        @NotBlank
        String name,

        @NotBlank
        @Pattern(regexp = "male|female")
        String gender,

        @NotBlank
        @Pattern(regexp = "\\d{8}")
        String birthDate,

        @NotBlank
        @Pattern(regexp = "solar|lunar")
        String calendarType,

        @Pattern(regexp = "([01]\\d|2[0-3]):[0-5]\\d")
        String birthTime

) {
}