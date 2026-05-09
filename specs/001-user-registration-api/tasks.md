---

description: "Task list for User Registration API"
---

# Tasks: User Registration API

**Input**: Design documents from `/specs/001-user-registration-api/`
**Prerequisites**: plan.md, spec.md, research.md, data-model.md, contracts/user-registration.openapi.yaml, quickstart.md

**Tests**: Unit tests and functional tests are mandatory for every user story.

**Organization**: Tasks are grouped by user story to enable independent implementation and testing.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: Can run in parallel (different files, no dependencies)
- **[Story]**: User story label for story-phase tasks only
- Every task includes an exact file path

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Verify project structure and dependencies needed before feature work.

- [X] T001 Verify Spring Web MVC, Validation, AOP, Lombok, and test dependencies in build.gradle
- [X] T002 [P] Verify N-layer package directories exist under src/main/java/com/cat/user/service/
- [X] T003 [P] Verify test package directories exist under src/test/java/com/cat/user/service/

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Shared contracts and infrastructure required before any user story implementation.

**CRITICAL**: No user story work can begin until this phase is complete.

- [X] T004 Update OpenAPI contract for POST /api/v1/users in specs/001-user-registration-api/contracts/user-registration.openapi.yaml
- [X] T005 Define common error response DTO fields in src/main/java/com/cat/user/service/dto/ErrorResponse.java
- [X] T006 Ensure global API exception handler maps validation and business errors in src/main/java/com/cat/user/service/exception/ApiExceptionHandler.java
- [X] T007 Ensure centralized AOP logging covers controller/service execution without business-logic logs in src/main/java/com/cat/user/service/logging/LoggingAspect.java

**Checkpoint**: Shared API contract, errors, and cross-cutting logging are ready.

---

## Phase 3: User Story 1 - Register a New User (Priority: P1) MVP

**Goal**: A valid POST request creates an in-memory user and returns status 201 with a UUID and echoed user data.

**Independent Test**: Send a valid request to `/api/v1/users` and verify status 201, UUID id, echoed fields, and storage for later lookup.

### Tests for User Story 1 (MANDATORY)

- [X] T008 [P] [US1] Add service unit test for successful user creation in src/test/java/com/cat/user/service/service/DefaultUserServiceTest.java
- [X] T009 [P] [US1] Add functional test for POST /api/v1/users returning 201 and response body in src/test/java/com/cat/user/service/controller/UserControllerFunctionalTest.java

### Implementation for User Story 1

- [X] T010 [P] [US1] Define User domain fields id, nombre, apellido, direccion, telefono, correo in src/main/java/com/cat/user/service/domain/User.java
- [X] T011 [P] [US1] Define CreateUserRequest fields nombre, apellido, direccion, telefono, correo in src/main/java/com/cat/user/service/dto/CreateUserRequest.java
- [X] T012 [P] [US1] Define UserResponse fields id, nombre, apellido, direccion, telefono, correo in src/main/java/com/cat/user/service/dto/UserResponse.java
- [X] T013 [US1] Define create-user service contract in src/main/java/com/cat/user/service/service/UserService.java
- [X] T014 [US1] Define save and correo lookup repository contract in src/main/java/com/cat/user/service/repository/UserRepository.java
- [X] T015 [US1] Implement in-memory user storage and save behavior in src/main/java/com/cat/user/service/repository/InMemoryUserRepository.java
- [X] T016 [US1] Implement UUID generation, domain creation, persistence, and response mapping in src/main/java/com/cat/user/service/service/DefaultUserService.java
- [X] T017 [US1] Implement versioned POST /api/v1/users endpoint returning status 201 in src/main/java/com/cat/user/service/controller/UserController.java
- [X] T018 [US1] Run US1 unit and functional tests with ./gradlew test using build.gradle

**Checkpoint**: User Story 1 is independently functional and testable as the MVP.

---

## Phase 4: User Story 2 - Reject Missing Required Fields (Priority: P2)

**Goal**: Missing, blank, or invalid request fields return status 400 and identify the field to fill.

**Independent Test**: Send requests missing each required field and verify status 400 and field-specific error payloads.

### Tests for User Story 2 (MANDATORY)

- [X] T019 [P] [US2] Add service/unit validation coverage for blank required values in src/test/java/com/cat/user/service/service/DefaultUserServiceTest.java
- [X] T020 [P] [US2] Add functional tests for missing nombre, apellido, direccion, telefono, correo, and invalid correo in src/test/java/com/cat/user/service/controller/UserControllerFunctionalTest.java

### Implementation for User Story 2

- [X] T021 [US2] Add non-blank and email validation annotations/messages to src/main/java/com/cat/user/service/dto/CreateUserRequest.java
- [X] T022 [US2] Map request validation failures to status 400 with message and field in src/main/java/com/cat/user/service/exception/ApiExceptionHandler.java
- [X] T023 [US2] Ensure UserController triggers DTO validation for POST /api/v1/users in src/main/java/com/cat/user/service/controller/UserController.java
- [X] T024 [US2] Run US2 unit and functional tests with ./gradlew test using build.gradle

**Checkpoint**: User Story 2 rejects invalid input independently without changing the successful registration flow.

---

## Phase 5: User Story 3 - Reject Duplicate Email (Priority: P3)

**Goal**: A second registration using an existing correo returns status 400 with a user-existing message.

**Independent Test**: Register a user, repeat registration with the same correo, and verify status 400 and duplicate-user message.

### Tests for User Story 3 (MANDATORY)

- [X] T025 [P] [US3] Add service unit tests for duplicate correo rejection and case-insensitive lookup in src/test/java/com/cat/user/service/service/DefaultUserServiceTest.java
- [X] T026 [P] [US3] Add functional test for duplicate correo returning status 400 and usuario existente message in src/test/java/com/cat/user/service/controller/UserControllerFunctionalTest.java

### Implementation for User Story 3

- [X] T027 [US3] Implement case-insensitive correo lookup in src/main/java/com/cat/user/service/repository/InMemoryUserRepository.java
- [X] T028 [US3] Ensure DuplicateEmailException represents existing-user business failure in src/main/java/com/cat/user/service/exception/DuplicateEmailException.java
- [X] T029 [US3] Reject duplicate correo before saving in src/main/java/com/cat/user/service/service/DefaultUserService.java
- [X] T030 [US3] Map DuplicateEmailException to status 400 with usuario existente message in src/main/java/com/cat/user/service/exception/ApiExceptionHandler.java
- [X] T031 [US3] Run US3 unit and functional tests with ./gradlew test using build.gradle

**Checkpoint**: All user stories work independently and together.

---

## Phase 6: Polish & Cross-Cutting Concerns

**Purpose**: Final verification and cleanup across the feature.

- [X] T032 [P] Verify no routine operational logs were added to src/main/java/com/cat/user/service/service/DefaultUserService.java
- [X] T033 [P] Verify controller does not expose domain User directly in src/main/java/com/cat/user/service/controller/UserController.java
- [X] T034 [P] Verify quickstart examples match final contract in specs/001-user-registration-api/quickstart.md
- [X] T035 Run full regression test suite with ./gradlew test using build.gradle
- [X] T036 Review implementation against SOLID, DRY, and YAGNI in src/main/java/com/cat/user/service/

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: No dependencies.
- **Foundational (Phase 2)**: Depends on Setup completion and blocks all user stories.
- **User Story 1 (Phase 3)**: Depends on Foundational; delivers MVP.
- **User Story 2 (Phase 4)**: Depends on Foundational and can be implemented after or alongside US1 once shared DTO/controller files are coordinated.
- **User Story 3 (Phase 5)**: Depends on US1 persistence behavior.
- **Polish (Phase 6)**: Depends on desired user stories being complete.

### User Story Dependencies

- **US1 Register a New User**: Required MVP and prerequisite for duplicate testing.
- **US2 Reject Missing Required Fields**: Independent validation increment after foundational error handling.
- **US3 Reject Duplicate Email**: Depends on US1 creating and storing users.

### Within Each User Story

- Tests before implementation.
- Domain and DTOs before services.
- Repository contracts before service persistence behavior.
- Services before controllers.
- Centralized exception mapping before story completion.
- Run targeted tests at each checkpoint.

---

## Parallel Opportunities

- T002 and T003 can run in parallel.
- T008 and T009 can run in parallel.
- T010, T011, and T012 can run in parallel.
- T019 and T020 can run in parallel.
- T025 and T026 can run in parallel.
- T032, T033, and T034 can run in parallel after implementation.

## Parallel Example: User Story 1

```bash
Task: "T008 [P] [US1] Add service unit test for successful user creation in src/test/java/com/cat/user/service/service/DefaultUserServiceTest.java"
Task: "T009 [P] [US1] Add functional test for POST /api/v1/users returning 201 and response body in src/test/java/com/cat/user/service/controller/UserControllerFunctionalTest.java"
Task: "T010 [P] [US1] Define User domain fields id, nombre, apellido, direccion, telefono, correo in src/main/java/com/cat/user/service/domain/User.java"
Task: "T011 [P] [US1] Define CreateUserRequest fields nombre, apellido, direccion, telefono, correo in src/main/java/com/cat/user/service/dto/CreateUserRequest.java"
Task: "T012 [P] [US1] Define UserResponse fields id, nombre, apellido, direccion, telefono, correo in src/main/java/com/cat/user/service/dto/UserResponse.java"
```

---

## Implementation Strategy

### MVP First (US1 Only)

1. Complete Phase 1: Setup.
2. Complete Phase 2: Foundational.
3. Complete Phase 3: User Story 1.
4. Run `./gradlew test`.
5. Validate successful `POST /api/v1/users` behavior from quickstart.md.

### Incremental Delivery

1. Deliver US1 successful registration.
2. Add US2 required-field and invalid-correo validation.
3. Add US3 duplicate-correo rejection.
4. Run full regression tests after each increment.

### Format Validation

- All tasks use `- [ ] T###` checklist format.
- User story tasks include `[US1]`, `[US2]`, or `[US3]`.
- Parallel tasks use `[P]` only when they touch different files or can run before dependent implementation.
- Every task includes a concrete file path or an explicit project command.
