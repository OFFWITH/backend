package com.offwith.backend.service;

import com.offwith.backend.dto.response.IdolResponse;
import com.offwith.backend.dto.response.IdolSearchResponse;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;

@Service
public class IdolService {

    // 임시 아이돌 데이터
    private final List<IdolResponse> idols = List.of(

            new IdolResponse(
                    1, "장원영", "IVE",
                    "female", "20040831", "solar", null
            ),

            new IdolResponse(
                    2, "장하오", "ZEROBASEONE",
                    "male", "20000725", "solar", null
            ),

            new IdolResponse(
                    3, "민지", "NewJeans",
                    "female", "20040507", "solar", null
            ),

            new IdolResponse(
                    4, "안유진", "IVE",
                    "female", "20030901", "solar", null
            ),

            new IdolResponse(
                    5, "뷔", "BTS",
                    "male", "19951230", "solar", null
            ),

            new IdolResponse(
                    6, "진", "BTS",
                    "male", "19921204", "solar", null
            )
    );

    // 아이돌 검색
    public IdolSearchResponse search(String query) {

        if (query == null || query.isBlank()) {
            return new IdolSearchResponse(List.of());
        }

        String keyword = query.trim().toLowerCase(Locale.ROOT);

        List<IdolResponse> results = idols.stream()
                .filter(idol ->
                        idol.name()
                                .toLowerCase(Locale.ROOT)
                                .contains(keyword)
                                ||
                                idol.groupName()
                                        .toLowerCase(Locale.ROOT)
                                        .contains(keyword)
                )
                .toList();

        return new IdolSearchResponse(results);
    }
}