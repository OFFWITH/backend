package com.offwith.backend.controller;

import com.offwith.backend.dto.response.IdolSearchResponse;
import com.offwith.backend.service.IdolService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/idols")
public class IdolController {

    private final IdolService idolService;

    public IdolController(IdolService idolService) {
        this.idolService = idolService;
    }

    @GetMapping("/search")
    public IdolSearchResponse search(
            @RequestParam(name = "query", defaultValue = "")
            String query
    ) {
        return idolService.search(query);
    }
}