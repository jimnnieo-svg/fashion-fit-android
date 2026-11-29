# FashionFit · 초기 Android 프로토타입 | 사진으로 확인하는 체형과 코디 추천

옷을 고를 때 사이즈표와 후기로 체형을 추측하는 대신, 사진 한 장으로 체형을 확인하고 코디 제안까지 이어지는 흐름을 화면으로 먼저 만든 Android 앱입니다.

이 저장소는 **캡스톤 팀 프로젝트의 초기 화면 단계(2026-06)** 입니다. 실제 구현(체형 분석, 3D 아바타, AI 가상 피팅)은 팀 저장소 [`JEC0387/capston-second`](https://github.com/JEC0387/capston-second)에 있습니다.

## 해결하려던 문제

체형에 맞는 옷을 고르려면 어깨·허리·골반 비율을 알아야 하지만, 지금은 줄자로 재거나 사이즈표를 눈대중으로 맞히는 방법뿐입니다. 이 프로젝트는 **촬영 → 체형 확인 → 코디 추천 → 옷장 보관** 네 단계를 앱 안에서 끝내는 것을 목표로 했고, 이 저장소에는 그중 화면 구조와 카메라 화면, 서버 통신 규격을 먼저 올려 두었습니다.

## 데모 사이트

브라우저에서 바로 열리는 Fashion AI 웹 데모입니다. (실제 구현·검증 결과는 팀 저장소 기준) [Fashion AI 웹 데모 열기](https://fashionai-desktop-20261123.exactparakeet1.chatgpt.site/)

## 이 저장소에 있는 것 / 없는 것

| 구분 | 내용 |
|---|---|
| 화면 | 온보딩, 홈, 체형 분석(카메라), 분석 결과, 코디 추천, 옷장, 마이페이지 7개 Activity와 하단 내비게이션 이동 |
| 카메라 | CameraX 1.3.1 미리보기(`PreviewView`)와 카메라 권한 요청 |
| 목록 | `CoordiAdapter`, `TrendAdapter` (RecyclerView) |
| 서버 규격 | Retrofit `ApiService.uploadImage()` — 사진 multipart를 `POST analyze`로 보내 `bodyType·confidence·message`를 받는 형식 정의 |
| 없는 것 | 실제 촬영·분석·추천 로직, 서버 코드, 데이터 저장 (아래 "아직 안 되는 것" 참고) |

## 기술 스택

| 항목 | 값 |
|---|---|
| 언어·화면 | Kotlin, Android View(XML) + Material Components |
| 카메라 | CameraX 1.3.1 (core, camera2, lifecycle, view) |
| 네트워크 | Retrofit 2.9.0 + Gson converter |
| 빌드 | AGP 9.1.1, Gradle 9.3.1, Java 11 타깃, `compileSdk 36` / `minSdk 24` |
| 패키지 | `com.example.capston` (매니페스트 앱 이름은 `Capston`) |

## 내가 한 일

- 캡스톤에서 다룰 사용자 흐름(촬영 → 분석 → 추천 → 옷장)을 화면 7개로 먼저 확정하고, 화면 사이 이동과 뒤로가기·하단 탭 동작을 연결했습니다.
- CameraX로 카메라 미리보기 화면을 만들고, 촬영 결과를 결과 화면으로 넘기는 경로를 잡았습니다.
- 서버 담당이 붙을 수 있도록 Retrofit 요청/응답 형식(`AnalysisResponse`)과 에뮬레이터에서 로컬 서버로 붙는 주소(`10.0.2.2:3000`)를 정해 두었습니다.
- 커밋 기록은 **1건(2026-06-09, 본인 계정)** 입니다. 화면 작업을 한 번에 올린 상태라 화면별 작업 시점은 이 저장소 기록으로 확인되지 않습니다.

## 팀 저장소 기여 기록

실제 구현이 있는 팀 저장소 [`JEC0387/capston-second`](https://github.com/JEC0387/capston-second)(public)에서의 기록입니다.

| 항목 | 값 |
|---|---|
| 팀 저장소 `main` 전체 커밋 | 313건 |
| 본인 계정에 연결된 커밋 | 192건 (`jimnnieo@gmail.com` — 작성자 표기 `unknown` 143건, `jimnnieo-svg` 48건, `이지민` 1건) |
| 계정에 연결되지 않은 커밋 | 35건 (학교 이메일 `scsw02@fsst.cc`, 작성자 표기 `Lee Ji-min`) — 현재 그 이메일에 접근할 수 없어 GitHub 기여자 목록에는 빠져 있습니다 |
| 같은 사람 기준 합계 | 227건 (313건의 72%) |
| 머지된 Pull Request | [#19](https://github.com/JEC0387/capston-second/pull/19) (+50,366 / −2,799), [#23](https://github.com/JEC0387/capston-second/pull/23) (+1,730 / −296) |

커밋만 따로 보기: [팀 저장소 커밋 · author=jimnnieo-svg](https://github.com/JEC0387/capston-second/commits/main?author=jimnnieo-svg)

팀 기능 중 본인이 구현한 범위와 코드 위치는 [Fashion AI 기여 정리](https://github.com/jimnnieo-svg/jimnnieo-svg/blob/main/docs/fashion-ai.md)에 파일·줄 단위로 정리해 두었습니다.

## 검증

- 이 저장소의 자동 테스트는 Android Studio가 만든 기본 테스트 2개(`ExampleUnitTest`, `ExampleInstrumentedTest`)뿐입니다. 화면 기능에 대한 테스트나 실기기 검증 기록은 없습니다.
- 화면·카메라 동작은 코드로만 확인할 수 있고, 실행 결과 캡처나 빌드 로그는 이 저장소에 없습니다.
- 팀 저장소에서의 실기기 검증(S25+ AI 피팅 생성·저장·재열기, APK 18633)은 위 Fashion AI 기여 정리에 근거 링크와 함께 정리되어 있습니다.

## 실행 방법

1. Android Studio에서 이 저장소를 엽니다 (JDK 17 이상, Android SDK Platform 36).
2. 에뮬레이터 또는 Android 7.0(API 24) 이상 기기에서 실행합니다.
3. 카메라 화면은 권한 허용 후 미리보기가 뜹니다. 서버가 없어도 화면 이동은 됩니다.

## 아직 안 되는 것

- **촬영 → 분석**: `AnalysisActivity`는 카메라 미리보기만 띄우고, 촬영 버튼은 실제 캡처 대신 고정 URI(`content://media/external/images/media/12345`)를 결과 화면에 넘깁니다.
- **분석 결과**: `ResultActivity`의 체형 유형·어깨 너비·체지방률·추천 스타일은 화면 확인용 고정 문자열(`슬림형`, `보통`, `낮음`, `슬림핏·미니멀룩`)입니다.
- **추천**: 체형 값이 전달되지 않으면 `모래시계형`으로 표시합니다.
- **서버**: `RetrofitClient`가 `http://10.0.2.2:3000/`로 `POST analyze`를 정의만 하고 있으며, 이 API를 호출하는 코드와 서버는 이 저장소에 없습니다.
- **옷장·마이페이지**: 화면과 내비게이션만 있고 저장·조회 기능은 없습니다.
- **데이터 저장**: 로컬 DB나 계정 개념이 없어 앱을 닫으면 상태가 남지 않습니다.
- **의존성 표기 불일치**: `app/build.gradle.kts`의 라이브러리 버전과 `gradle/libs.versions.toml`의 항목이 서로 다릅니다(빌드는 `build.gradle.kts` 값 사용). 정리 대상으로만 기록하고 코드는 수정하지 않았습니다.

## 화면 문구에 대하여

홈·마이페이지·추천 화면의 인사 문구에 이름("지민")이 하드코딩되어 있습니다. 화면 확인용 문구이며 연락처·주소 등 다른 개인정보는 들어 있지 않습니다.

---

팀 프로젝트 최종 구현: [JEC0387/capston-second](https://github.com/JEC0387/capston-second) · 발표 영상: [FashionFit 캡스톤 최종 발표](https://www.youtube.com/watch?v=6TrEPlsQ6sA)
