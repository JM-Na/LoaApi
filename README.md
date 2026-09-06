# LoaApi

Lost Ark Open API를 Spring 애플리케이션에서 일관된 방식으로 호출하기 위한 API 중계 서버입니다. OpenFeign Client에 인증 헤더와 공통 요청 설정을 모으고, 기능 영역별 Controller로 외부 API 호출을 분리했습니다.

## 제공 영역

- Armories: 캐릭터 장비와 프로필 정보
- Auctions: 경매장 검색
- Characters: 캐릭터 정보
- Game Contents: 게임 콘텐츠 정보
- Markets: 거래소 정보
- News: 공지와 뉴스

## 구조

```mermaid
flowchart LR
    C[Client] --> R[REST Controller]
    R --> F[OpenFeign Client]
    F --> G[Feign Configuration]
    G --> A[Lost Ark Open API]
```

```text
src/main/java/jmna/loaapi
├─ controller       # 기능 영역별 REST endpoint
├─ feign/client     # Lost Ark Open API 선언형 Client
├─ feign/config     # 인증 헤더와 공통 Feign 설정
└─ LoaApiApplication.java
```

## 구현 포인트

- 반복되는 외부 API URL과 HTTP 호출 코드를 OpenFeign Client로 선언했습니다.
- API 인증 헤더를 `RequestInterceptor`에서 공통 처리합니다.
- 외부 API의 Armories, Auctions, Characters, Game Contents, Markets, News 영역을 Controller 단위로 구분했습니다.

## 기술 스택

- Java 17
- Spring Boot 3.3.3
- Spring Web
- Spring Cloud OpenFeign 4.1.3
- Gradle

## 실행 방법

### 준비 사항

- Java 17
- [Lost Ark Open API](https://developer-lostark.game.onstove.com/)에서 발급한 API Key

`src/main/resources/application.properties`를 만들고 API Key를 설정합니다.

```properties
smilegate.jwt=YOUR_API_KEY
```

인증 정보가 포함된 설정 파일은 저장소에 커밋하지 않습니다.

```bash
./gradlew bootRun
```

Windows에서는 다음 명령을 사용할 수 있습니다.

```powershell
.\gradlew.bat bootRun
```

## 관련 프로젝트

- [LoaCalc](https://github.com/JM-Na/LoaCalc): 캐릭터·거래소 데이터를 성장 비용 계산으로 확장한 웹 서비스


