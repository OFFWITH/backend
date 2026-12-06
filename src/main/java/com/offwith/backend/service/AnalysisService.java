package com.offwith.backend.service;

import com.offwith.backend.dto.request.AnalysisRequest;
import com.offwith.backend.dto.request.MemberRequest;
import com.offwith.backend.dto.response.*;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AnalysisService {

    // 임시 분석 결과 저장소
    private final Map<String, AnalysisResponse> analyses =
            new ConcurrentHashMap<>();

    // 1. 분석 요청 처리
    public AnalysisResponse analyze(AnalysisRequest request) {

        String analysisId = UUID.randomUUID().toString();

        int memberCount = request.members().size();
        boolean isIndividual = memberCount == 1;

        String analysisType =
                isIndividual ? "individual" : "group";

        List<MemberResponse> members = new ArrayList<>();

        // 개인별 분석 결과 생성
        for (int i = 0; i < memberCount; i++) {

            MemberRequest member = request.members().get(i);

            members.add(
                    createMemberResponse(
                            member,
                            i + 1,
                            isIndividual
                    )
            );
        }

        // 다인원인 경우에만 궁합 결과 생성
        CompatibilityResponse compatibility = null;

        if (!isIndividual) {
            compatibility = createCompatibility(members);
        }

        String caution = isIndividual
                ? "무리한 오프 일정과 충동적인 소비에 주의하세요."
                : "굿즈 소비 기준과 오프 일정을 미리 조율하세요.";

        String tip = isIndividual
                ? "자신의 덕질 페이스를 유지해 보세요."
                : null;

        AnalysisResponse response = new AnalysisResponse(
                analysisId,
                analysisType,
                memberCount,
                members,
                compatibility,
                caution,
                tip
        );

        // 임시 저장
        analyses.put(analysisId, response);

        return response;
    }

    // 2. 개인별 분석 결과 생성
    private MemberResponse createMemberResponse(
            MemberRequest member,
            int memberId,
            boolean isIndividual
    ) {

        CharacterResponse character =
                createCharacter(memberId);

        StatsResponse stats =
                createStats(memberId);

        String dayPillar = isIndividual
                ? null
                : (memberId % 2 == 1 ? "甲子" : "乙丑");

        return new MemberResponse(
                memberId,
                member.name(),
                dayPillar,
                character,
                stats
        );
    }

    // 3. 임시 캐릭터 정보 생성
    private CharacterResponse createCharacter(int memberId) {

        if (memberId % 2 == 1) {

            return new CharacterResponse(
                    1,
                    "열정적인 선봉장",
                    "누구보다 적극적으로 오프를 즐기는 유형",
                    List.of("열정", "직진", "행동파"),
                    "/characters/01.png"
            );

        } else {

            return new CharacterResponse(
                    2,
                    "치밀한 전략가",
                    "계획적으로 덕질을 즐기는 유형",
                    List.of("계획", "실속", "정보"),
                    "/characters/02.png"
            );
        }
    }

    // 4. 임시 개인 스탯 생성
    private StatsResponse createStats(int memberId) {

        if (memberId % 2 == 1) {

            return new StatsResponse(
                    new StatResponse(95, "오프 일정에 적극적이에요."),
                    new StatResponse(80, "굿즈 소비에 과감해요."),
                    new StatResponse(85, "애정 표현에 적극적이에요."),
                    new StatResponse(60, "실패에 영향을 받는 편이에요."),
                    new StatResponse(75, "오프 정보를 빠르게 파악해요.")
            );

        } else {

            return new StatsResponse(
                    new StatResponse(70, "효율적으로 오프를 즐겨요."),
                    new StatResponse(55, "계획적인 소비를 선호해요."),
                    new StatResponse(65, "차분하게 애정을 표현해요."),
                    new StatResponse(90, "예상치 못한 상황에도 침착해요."),
                    new StatResponse(95, "정보 수집 능력이 뛰어나요.")
            );
        }
    }

    // 5. 다인원 궁합 결과 생성
    private CompatibilityResponse createCompatibility(
            List<MemberResponse> members
    ) {

        List<PairCompatibilityResponse> pairs =
                new ArrayList<>();

        // 두 명씩 조합 생성
        for (int i = 0; i < members.size(); i++) {

            for (int j = i + 1; j < members.size(); j++) {

                pairs.add(
                        new PairCompatibilityResponse(
                                List.of(
                                        members.get(i).memberId(),
                                        members.get(j).memberId()
                                ),
                                "서로의 부족한 부분을 채워주는 조합이에요.",
                                "찰떡 오프 메이트"
                        )
                );
            }
        }

        // 임시 전체 궁합
        OverallCompatibilityResponse overall =
                new OverallCompatibilityResponse(
                        "행동력과 정보력이 조화를 이루는 조합이에요.",
                        "찰떡 오프 메이트"
                );

        // 임시 스탯별 궁합 점수
        CompatibilityStatsResponse stats =
                new CompatibilityStatsResponse(
                        85,
                        70,
                        90,
                        95,
                        98
                );

        // 임시 궁합 총점
        int totalScore = 88;

        return new CompatibilityResponse(
                pairs,
                overall,
                stats,
                totalScore,
                "서로 다른 덕질 스타일이 긍정적인 시너지를 만들어내요.",
                "찰떡 궁합"
        );
    }

    // 6. 기존 분석 결과 조회
    public AnalysisResponse getAnalysis(String analysisId) {

        AnalysisResponse response = analyses.get(analysisId);

        if (response == null) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "분석 결과를 찾을 수 없습니다."
            );
        }

        return response;
    }
}