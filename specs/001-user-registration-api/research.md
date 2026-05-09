# Research: User Registration API

## Decision: Use the existing Java 17/Spring Boot service stack

**Rationale**: The repository is a Spring Boot Java service with Web MVC,
Validation, AspectJ-based AOP, and test dependencies configured. Java 17 is the
available local toolchain and is sufficient for the feature. Reusing the current
stack keeps the feature aligned with project conventions and avoids unnecessary
setup.

**Alternatives considered**: Introducing a different framework or module was
rejected because the existing service already supports the required HTTP,
validation, AOP, and test behavior.

## Decision: Store users in an in-memory repository

**Rationale**: The specification requires in-memory storage. A repository
interface with an in-memory implementation preserves the mandated repository
layer while keeping persistence limited to runtime.

**Alternatives considered**: Database persistence was rejected because it is
outside the requested scope and would violate YAGNI for this feature.

## Decision: Expose `POST /api/v1/users`

**Rationale**: The user requested `/users` as the resource context, and the
constitution requires explicit API versioning. `POST /api/v1/users` satisfies
both requirements.

**Alternatives considered**: Unversioned `POST /users` was rejected because it
violates the API versioning principle.

## Decision: Validate required fields and email format at the DTO boundary

**Rationale**: Required fields are part of the request contract. Validating at
the DTO/controller boundary gives consistent status 400 responses before service
business rules run. The unresolved clarification question is resolved
conservatively: invalid correo format returns 400.

**Alternatives considered**: Accepting any non-blank correo was rejected because
the spec already identifies invalid email format as an edge case and accepting it
would store low-quality data.

## Decision: Enforce correo uniqueness case-insensitively in service behavior

**Rationale**: Email uniqueness is a business rule. Case-insensitive comparison
prevents duplicates that differ only by letter casing and matches the spec
assumption.

**Alternatives considered**: Case-sensitive uniqueness was rejected because it
creates surprising duplicate records for the same apparent email address.

## Decision: Map duplicate correo to status 400 with a typed exception

**Rationale**: The acceptance criteria require status 400 and a user already
exists message. A typed exception keeps business logic explicit and lets the
global handler own HTTP error response mapping.

**Alternatives considered**: Returning null/optional error values from services
was rejected because it weakens service contracts and duplicates controller
error logic.

## Decision: Keep routine operational logging in AOP

**Rationale**: The constitution forbids routine entry, exit, timing, or
diagnostic logs in business logic. AOP centralizes logging without polluting the
registration service.

**Alternatives considered**: Logger calls in service methods were rejected
because they violate the non-negotiable logging principle.
