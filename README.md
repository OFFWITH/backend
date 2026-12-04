# OFFWITH Backend

K-POP 팬들의 사주 기반 캐릭터 분석 및 오프 메이트 궁합 서비스 백엔드

## Tech Stack

- Java 21
- Spring Boot 4.1.3
- Gradle
- Spring Web
- Swagger / OpenAPI

## Run

Windows:

```powershell
.\gradlew.bat bootRun
```

## API

- Health Check: `GET /api/health`
- Swagger UI: `http://localhost:8080/swagger-ui/index.html`

## Planned Features

- 개인 사주 분석
- 캐릭터 유형 및 스탯 분석
- 다인원 궁합 분석
- 아이돌 프리셋 및 검색
- 분석 결과 저장 및 공유