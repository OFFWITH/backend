package com.offwith.backend.controller;

import com.offwith.backend.dto.request.AnalysisRequest;
import com.offwith.backend.dto.response.AnalysisResponse;
import com.offwith.backend.service.AnalysisService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/analyses")
public class AnalysisController {

    private final AnalysisService analysisService;

    public AnalysisController(AnalysisService analysisService) {
        this.analysisService = analysisService;
    }

    // 1. 개인 및 다인원 사주 분석
    @PostMapping
    public AnalysisResponse analyze(
            @Valid @RequestBody AnalysisRequest request
    ) {
        return analysisService.analyze(request);
    }

    // 2. 기존 분석 결과 조회
    @GetMapping("/{analysis_id}")
    public AnalysisResponse getAnalysis(
            @PathVariable("analysis_id") String analysisId
    ) {
        return analysisService.getAnalysis(analysisId);
    }
}