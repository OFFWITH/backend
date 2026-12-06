package com.offwith.backend.dto.response;

import java.util.List;

public record CharacterResponse(

        int characterId,
        String name,
        String description,
        List<String> keywords,
        String imageUrl

) {
}