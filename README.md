# LoaApi

Lost Ark Open API를 Spring 애플리케이션에서 일관된 방식으로 호출하기 위한 API 중계 서버입니다. OpenFeign Client에 인증 헤더와 공통 요청 설정을 모으고, 기능 영역별 Controller로 외부 API 호출을 분리했습니다.

## 제공 영역

- Armories: 캐릭터 장비와 프로필 정보
- Auctions: 경매장 검색
- Characters: 캐릭터 정보
- Game Contents: 게임 콘텐츠 정보
- Markets: 거래소 정보
- News: 공지와 뉴스

### 호출 예시

| HTTP 요청 | 반환 값 |
| --- | --- |
| `GET /armories/characters/{characterName}/profiles` | 캐릭터 프로필 |
| `GET /news/events` | 진행 중인 이벤트 목록을 담은 외부 응답 |
| `GET /markets/items/{itemId}` | 아이템 ID별 거래소 데이터 |
| `POST /auctions/items` | JSON 검색 조건에 해당하는 경매 결과 |

캐릭터 이름은 URL 경로에 인코딩합니다. 경매 요청 본문은 [RequestAuctionItems](src/main/java/jmna/loaapi/feign/client/auctions/items/request/RequestAuctionItems.java)와 [경매 컨트롤러](src/main/java/jmna/loaapi/controller/AuctionController.java)에서 확인할 수 있습니다.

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

로컬 `application.properties`에서 [Feign 클라이언트](src/main/java/jmna/loaapi/feign/client/armories/ArmoryClient.java)가 사용할 API 기본 주소와 인증 토큰을 지정합니다. 인터셉터가 `bearer` 접두어를 붙이므로 토큰 값만 입력합니다.

```properties
smilegate.url=https://developer-lostark.game.onstove.com
smilegate.jwt=${LOSTARK_API_TOKEN}
```

인증 정보가 포함된 설정 파일은 저장소에 커밋하지 않습니다.

```bash
sh gradlew bootRun
```

Windows에서는 다음 명령을 사용할 수 있습니다.

```powershell
.\gradlew.bat bootRun
```

서버가 기본 포트에서 실행 중이면 `curl http://localhost:8080/news/events`로 중계 응답을 확인할 수 있습니다. [서비스 테스트](src/test/java/jmna/loaapi/feign/client)는 외부 API를 호출하므로 실행 시 유효한 토큰과 네트워크 연결이 필요합니다.

## 관련 프로젝트

- [LoaCalc](https://github.com/JM-Na/LoaCalc): 캐릭터·거래소 데이터를 성장 비용 계산으로 확장한 웹 서비스
