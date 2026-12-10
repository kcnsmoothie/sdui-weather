# sdui-weather

이 문서는 어떤 AI 코딩 도구(Claude Code, Codex, Cursor, Copilot, Gemini 등)를 쓰든 공통으로 따르는 프로젝트 규칙이다.
작업 전에 아래 "컨벤션 문서" 중 해당하는 문서를 읽고 따른다.

## 프로젝트 개요
SDUI(Server-Driven UI) 방식을 학습하기 위한 날씨 기반 서비스 스터디 프로젝트

## 기술 스택
- Java 21
- Spring Boot 4.2.0 (Web MVC, Data JPA, Validation)
- Gradle 9.9.3 (Gradle Wrapper)
- Lombok
- 테스트: JUnit 5 (JUnit Platform)
<!-- DB는 정해지면 추가 -->

## 빌드 & 실행
```bash
./gradlew build       # 빌드
./gradlew bootRun     # 로컬 실행
./gradlew test        # 테스트
./gradlew clean build # 클린 빌드
```

## 컨벤션 문서
| 작업 | 문서 |
|---|---|
| 커밋 | `docs/conventions/commit.md` |
| 브랜치 생성·이름 | `docs/conventions/branch.md` |
| PR 생성 | `docs/conventions/pull-request.md` |
| 코드 리뷰 (PR 크기, Pn 룰) | `docs/conventions/review.md` |
| 코드 작성 | `docs/conventions/code-style.md` |
| 패키지 배치 | `docs/conventions/project-structure.md` |

## 핵심 규칙 요약
- 작업 흐름: 이슈 → 브랜치 → PR. PR 본문에 `Closes #{이슈번호}`를 적는다
- 브랜치: `{작업단위}/{이슈번호}-{description}` (예: `feat/12-weather-card`), 항상 최신 `develop`에서 생성
- 커밋: `{타입}: {제목}`, 허용 타입은 `feat`, `fix`, `refactor`, `chore`, `docs`, `test`, `style`
- PR: base는 `develop`, 1,000줄 이하
- 머지: 기본은 Squash and merge. PR 제목이 그대로 머지 커밋 메시지가 되므로 PR 제목도 커밋 형식(`{타입}: {제목}`)을 지킨다
- 커밋 메시지와 PR 본문에 Co-Authored-By나 AI 도구 서명 줄을 넣지 않는다
