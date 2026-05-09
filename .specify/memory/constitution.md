<!--
Sync Impact Report
Version change: template placeholder -> 1.0.0
Modified principles:
- Principle 1 placeholder -> I. N-Layer Architecture (NON-NEGOTIABLE)
- Principle 2 placeholder -> II. API Versioning by Default
- Principle 3 placeholder -> III. Unit and Functional Testing Discipline (NON-NEGOTIABLE)
- Principle 4 placeholder -> IV. Centralized Logging Through AOP
- Principle 5 placeholder -> V. SOLID, DRY, and YAGNI Engineering
Added sections:
- Architectural Constraints
- Development Workflow and Quality Gates
Removed sections:
- None
Templates requiring updates:
- updated: .specify/templates/plan-template.md
- updated: .specify/templates/spec-template.md
- updated: .specify/templates/tasks-template.md
- not present: .specify/templates/commands/*.md
- updated: AGENTS.md
Follow-up TODOs:
- None
-->
# User Service Constitution

## Core Principles

### I. N-Layer Architecture (NON-NEGOTIABLE)
Every backend feature MUST preserve an N-layer architecture with explicit
controller, service, domain, repository, dto, and exception packages. Controllers
MUST expose HTTP contracts only and delegate business decisions to services.
Services MUST coordinate use cases and enforce business rules. Domain classes
MUST represent business concepts without web concerns. Repositories MUST own data
access. DTOs MUST isolate API payloads from domain internals. Exception handling
MUST be centralized through typed exceptions and a global handler.

Rationale: strict layer boundaries keep the codebase testable, replaceable, and
understandable as the service grows.

### II. API Versioning by Default
Every new or changed endpoint MUST use explicit API versioning in its public
path, using `/api/v{major}/...` unless an approved feature plan documents a
compatible alternative. Breaking contract changes MUST create a new major API
version instead of mutating an existing one. Endpoint names MUST use RESTful
nouns, predictable HTTP methods, validation annotations, and consistent response
DTOs. Controllers MUST NOT expose domain entities directly.

Rationale: API versioning protects clients from accidental breaking changes and
makes compatibility decisions visible during design.

### III. Unit and Functional Testing Discipline (NON-NEGOTIABLE)
Every feature MUST include unit tests for service/domain behavior and functional
tests for HTTP endpoints or externally visible workflows. Tests MUST be planned
before implementation tasks are accepted, and each user story MUST define an
independent verification path. A change is incomplete until relevant unit and
functional tests pass locally through the project test command.

Rationale: unit tests protect business behavior, while functional tests prove
that the API contract works through the application boundary.

### IV. Centralized Logging Through AOP
Operational logging MUST be centralized through AOP or equivalent cross-cutting
infrastructure. Business logic MUST NOT contain routine entry, exit, timing, or
diagnostic logs. Any exception, audit, or request correlation logging MUST be
implemented in logging, exception, or infrastructure components so services
remain focused on business rules.

Rationale: centralized logging produces consistent observability and removes
duplicated logging code from the business layer.

### V. SOLID, DRY, and YAGNI Engineering
Implementation MUST follow SOLID principles, remove meaningful duplication, and
avoid speculative abstractions. New abstractions MUST exist only when they reduce
current complexity, enforce a real boundary, or match an established project
pattern. Code MUST stay cohesive, dependency direction MUST respect the layers,
and features MUST avoid unused configuration, dead code, and premature extension
points.

Rationale: disciplined design keeps the service simple enough to change without
blocking necessary growth.

## Architectural Constraints

This project is a Spring Boot Java service. Production code MUST use the package
shape below unless a constitution amendment changes the architecture:

```text
src/main/java/.../controller/
src/main/java/.../service/
src/main/java/.../domain/
src/main/java/.../repository/
src/main/java/.../dto/
src/main/java/.../exception/
src/main/java/.../logging/
```

The `logging` package is reserved for AOP and cross-cutting observability code.
The `exception` package is reserved for typed exceptions and global error
mapping. Domain objects MUST NOT depend on controllers, DTOs, web framework
types, or persistence implementation details. Controllers MUST depend on service
interfaces where practical, not concrete data-access implementations.

## Development Workflow and Quality Gates

Feature plans MUST pass a Constitution Check before research and again after
design. The check MUST verify layer placement, `/api/v{major}` endpoint paths,
DTO/domain separation, centralized exception handling, AOP logging, unit tests,
functional tests, and SOLID/DRY/YAGNI compliance.

Task generation MUST include explicit tasks for required tests, endpoint
versioning, DTO validation, exception mapping, and AOP logging when a feature
touches APIs or business behavior. Code review MUST reject changes that place
business logic in controllers, routine logs in services, unversioned endpoints,
or API payloads that expose domain entities directly.

## Governance

This constitution supersedes conflicting project habits, generated templates,
and ad hoc implementation preferences. Amendments require a documented rationale,
an explicit semantic version change, and synchronization of affected Spec Kit
templates and runtime guidance.

Versioning policy:
- MAJOR: removes or redefines a core principle or permits behavior previously
  forbidden by this constitution.
- MINOR: adds a principle, quality gate, or mandatory architectural constraint.
- PATCH: clarifies wording without changing required behavior.

Compliance review is mandatory during planning, task generation, implementation,
and code review. Any exception MUST be documented in the feature plan's
Complexity Tracking table with the reason and the rejected simpler alternative.

**Version**: 1.0.0 | **Ratified**: 2026-05-05 | **Last Amended**: 2026-05-05
