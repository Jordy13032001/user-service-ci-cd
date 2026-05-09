---

description: "Task list template for feature implementation"
---

# Tasks: [FEATURE NAME]

**Input**: Design documents from `/specs/[###-feature-name]/`
**Prerequisites**: plan.md (required), spec.md (required for user stories),
research.md, data-model.md, contracts/

**Tests**: Unit tests and functional tests are MANDATORY for every feature under
the project constitution. Include test tasks for each user story before
implementation tasks.

**Organization**: Tasks are grouped by user story to enable independent
implementation and testing of each story.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: Can run in parallel (different files, no dependencies)
- **[Story]**: Which user story this task belongs to (e.g., US1, US2, US3)
- Include exact file paths in descriptions

## Path Conventions

- Production code: `src/main/java/.../{controller,service,domain,repository,dto,exception,logging}/`
- Unit tests: `src/test/java/.../service/`
- Functional tests: `src/test/java/.../controller/`

<!--
  ============================================================================
  IMPORTANT: The tasks below are SAMPLE TASKS for illustration purposes only.

  The /speckit-tasks command MUST replace these with actual tasks based on:
  - User stories from spec.md (with priorities P1, P2, P3...)
  - Feature requirements from plan.md
  - Entities from data-model.md
  - Endpoints from contracts/
  - Constitution requirements for layering, versioning, AOP logging, and tests

  Tasks MUST be organized by user story so each story can be implemented,
  tested, delivered, and demonstrated independently.

  DO NOT keep these sample tasks in the generated tasks.md file.
  ============================================================================
-->

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Project initialization and basic structure

- [ ] T001 Create project structure per implementation plan
- [ ] T002 Initialize [language] project with [framework] dependencies
- [ ] T003 [P] Configure linting and formatting tools

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Core infrastructure that MUST be complete before ANY user story can
be implemented

**CRITICAL**: No user story work can begin until this phase is complete

Examples of foundational tasks (adjust based on your project):

- [ ] T004 Setup database schema and migrations framework
- [ ] T005 [P] Implement authentication/authorization framework
- [ ] T006 [P] Setup versioned API routing under `/api/v{major}/...`
- [ ] T007 Create base domain, DTO, and repository contracts that stories depend on
- [ ] T008 Configure centralized exception handling and AOP logging infrastructure
- [ ] T009 Setup environment configuration management

**Checkpoint**: Foundation ready - user story implementation can now begin in parallel

---

## Phase 3: User Story 1 - [Title] (Priority: P1) MVP

**Goal**: [Brief description of what this story delivers]

**Independent Test**: [How to verify this story works on its own]

### Tests for User Story 1 (MANDATORY)

> **NOTE: Write these tests FIRST, ensure they FAIL before implementation**

- [ ] T010 [P] [US1] Unit test for [service/domain behavior] in src/test/java/.../service/[Name]Test.java
- [ ] T011 [P] [US1] Functional test for [versioned endpoint/workflow] in src/test/java/.../controller/[Name]FunctionalTest.java

### Implementation for User Story 1

- [ ] T012 [P] [US1] Create/update domain model in src/main/java/.../domain/[Name].java
- [ ] T013 [P] [US1] Create/update request and response DTOs in src/main/java/.../dto/[Name].java
- [ ] T014 [US1] Implement repository contract/data access in src/main/java/.../repository/[Name]Repository.java
- [ ] T015 [US1] Implement service behavior in src/main/java/.../service/[Name]Service.java
- [ ] T016 [US1] Implement versioned endpoint in src/main/java/.../controller/[Name]Controller.java
- [ ] T017 [US1] Add validation and centralized exception mapping in src/main/java/.../exception/
- [ ] T018 [US1] Add or adjust AOP logging in src/main/java/.../logging/ without routine logs in services

**Checkpoint**: User Story 1 should be fully functional and testable independently

---

## Phase 4: User Story 2 - [Title] (Priority: P2)

**Goal**: [Brief description of what this story delivers]

**Independent Test**: [How to verify this story works on its own]

### Tests for User Story 2 (MANDATORY)

- [ ] T019 [P] [US2] Unit test for [service/domain behavior] in src/test/java/.../service/[Name]Test.java
- [ ] T020 [P] [US2] Functional test for [versioned endpoint/workflow] in src/test/java/.../controller/[Name]FunctionalTest.java

### Implementation for User Story 2

- [ ] T021 [P] [US2] Create/update domain and DTO types in src/main/java/.../
- [ ] T022 [US2] Implement repository/service behavior in src/main/java/.../
- [ ] T023 [US2] Implement versioned endpoint in src/main/java/.../controller/[Name]Controller.java
- [ ] T024 [US2] Add centralized exception mapping and AOP logging updates as needed
- [ ] T025 [US2] Integrate with User Story 1 components if required without breaking independent testability

**Checkpoint**: User Stories 1 and 2 should both work independently

---

## Phase 5: User Story 3 - [Title] (Priority: P3)

**Goal**: [Brief description of what this story delivers]

**Independent Test**: [How to verify this story works on its own]

### Tests for User Story 3 (MANDATORY)

- [ ] T026 [P] [US3] Unit test for [service/domain behavior] in src/test/java/.../service/[Name]Test.java
- [ ] T027 [P] [US3] Functional test for [versioned endpoint/workflow] in src/test/java/.../controller/[Name]FunctionalTest.java

### Implementation for User Story 3

- [ ] T028 [P] [US3] Create/update domain and DTO types in src/main/java/.../
- [ ] T029 [US3] Implement repository/service behavior in src/main/java/.../
- [ ] T030 [US3] Implement versioned endpoint in src/main/java/.../controller/[Name]Controller.java
- [ ] T031 [US3] Add centralized exception mapping and AOP logging updates as needed

**Checkpoint**: All user stories should now be independently functional

---

[Add more user story phases as needed, following the same pattern]

---

## Phase N: Polish & Cross-Cutting Concerns

**Purpose**: Improvements that affect multiple user stories

- [ ] TXXX [P] Documentation updates in docs/
- [ ] TXXX Code cleanup and refactoring for SOLID, DRY, and YAGNI compliance
- [ ] TXXX Performance optimization across all stories
- [ ] TXXX [P] Additional unit and functional regression tests in src/test/java/
- [ ] TXXX Security hardening
- [ ] TXXX Run quickstart.md validation
- [ ] TXXX Run full project test command

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: No dependencies - can start immediately
- **Foundational (Phase 2)**: Depends on Setup completion - BLOCKS all user stories
- **User Stories (Phase 3+)**: All depend on Foundational phase completion
- **Polish (Final Phase)**: Depends on all desired user stories being complete

### User Story Dependencies

- **User Story 1 (P1)**: Can start after Foundational - no dependencies on other stories
- **User Story 2 (P2)**: Can start after Foundational - may integrate with US1 but remains independently testable
- **User Story 3 (P3)**: Can start after Foundational - may integrate with US1/US2 but remains independently testable

### Within Each User Story

- Unit and functional tests MUST be written and fail before implementation
- Domain and DTO types before services
- Repository contracts before service code that depends on persistence
- Services before endpoints
- Core implementation before integration
- AOP logging and centralized exception handling before story completion
- Story complete before moving to next priority

### Parallel Opportunities

- All Setup tasks marked [P] can run in parallel
- Foundational tasks marked [P] can run in parallel within Phase 2
- Once Foundational completes, user stories can start in parallel if capacity allows
- Tests for a user story marked [P] can run in parallel
- Domain and DTO work in different files can run in parallel

---

## Parallel Example: User Story 1

```bash
# Launch all tests for User Story 1 together:
Task: "Unit test for [service/domain behavior] in src/test/java/.../service/[Name]Test.java"
Task: "Functional test for [versioned endpoint/workflow] in src/test/java/.../controller/[Name]FunctionalTest.java"

# Launch domain and DTO work together:
Task: "Create domain model in src/main/java/.../domain/[Name].java"
Task: "Create DTOs in src/main/java/.../dto/[Name].java"
```

---

## Implementation Strategy

### MVP First (User Story 1 Only)

1. Complete Phase 1: Setup
2. Complete Phase 2: Foundational
3. Complete Phase 3: User Story 1
4. STOP and VALIDATE: run unit and functional tests for User Story 1
5. Deploy/demo if ready

### Incremental Delivery

1. Complete Setup + Foundational
2. Add User Story 1, test independently, deploy/demo
3. Add User Story 2, test independently, deploy/demo
4. Add User Story 3, test independently, deploy/demo
5. Each story adds value without breaking previous stories

### Parallel Team Strategy

1. Team completes Setup + Foundational together
2. Once Foundational is done:
   - Developer A: User Story 1
   - Developer B: User Story 2
   - Developer C: User Story 3
3. Stories complete and integrate independently

---

## Notes

- [P] tasks = different files, no dependencies
- [Story] label maps task to a specific user story for traceability
- Each user story MUST be independently completable and testable
- Verify tests fail before implementing
- Commit after each task or logical group
- Stop at any checkpoint to validate story independently
- Avoid: vague tasks, unversioned endpoints, routine service logs, same file conflicts, cross-story dependencies that break independence
