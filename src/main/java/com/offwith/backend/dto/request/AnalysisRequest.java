package com.offwith.backend.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record AnalysisRequest(

        @NotNull
        @Size(min = 1, max = 4)
        List<@NotNull @Valid MemberRequest> members

) {
}