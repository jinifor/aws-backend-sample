# AWS Backend Sample

AWS 환경을 위한 Spring Boot 백엔드 샘플 프로젝트입니다.

## 기술 스택

### 핵심 프레임워크
- **Spring Boot**: 4.0.2
- **Java**: 21
- **Gradle**: Wrapper 포함

### 주요 라이브러리

#### Spring Boot Starters
- `spring-boot-starter-webmvc` - RESTful API 개발을 위한 Spring MVC
- `spring-boot-starter-data-jpa` - JPA를 통한 데이터베이스 액세스
- `spring-boot-starter-actuator` - 애플리케이션 모니터링 및 관리
- `spring-boot-starter-validation` - Bean Validation (JSR-380)

#### 데이터베이스
- **H2 Database** - 개발 및 테스트용 인메모리 데이터베이스
- ~~PostgreSQL~~ (현재 비활성화)

#### 개발 도구
- **Lombok** - 보일러플레이트 코드 자동 생성

#### 테스트
- JUnit 5 (JUnit Platform)
- Spring Boot Test
- Spring Boot Actuator Test
- Spring Data JPA Test
- Spring MVC Test


## 프로젝트 구조

```
src/
├── main/
│   ├── java/
│   │   └── com/gaia3d/app/
│   │       ├── AppApplication.java    # 메인 애플리케이션
│   │       └── api/
│   │           └── APIController.java  # REST API 컨트롤러
│   └── resources/
│       └── application.yaml            # 애플리케이션 설정
└── test/
    └── java/
```


## 시작하기

### 사전 요구사항
- JDK 21 이상
- Gradle (포함된 Wrapper 사용 가능)

### 빌드 및 실행

#### 프로젝트 빌드
```bash
./gradlew build
```

#### 애플리케이션 실행
```bash
./gradlew bootRun
```

또는 빌드 후 JAR 파일 실행:
```bash
java -jar build/libs/app-0.0.1-SNAPSHOT.jar
```

### 테스트 실행 
```bash
./gradlew test
```


## API 엔드포인트

애플리케이션이 실행되면 다음 URL로 접근할 수 있습니다:
- 메인 애플리케이션: `http://localhost:8080`
- 헬스체크: `http://localhost:8080/health`
- Actuator 헬스체크: `http://localhost:8080/actuator/health`


## 설정

`src/main/resources/application.yaml` 파일에서 애플리케이션 설정을 변경할 수 있습니다.


## 개발 환경

- **IDE**: IntelliJ IDEA 권장
- **빌드 도구**: Gradle
- **버전 관리**: Git


## 라이선스

이 프로젝트는 MIT License 라이선스 하에 배포됩니다.