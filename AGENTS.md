<!-- SPECKIT START -->
For additional context about technologies to be used, project structure,
shell commands, and other important information, read the current plan:
specs/001-user-registration-api/plan.md
<!-- SPECKIT END -->

## Project Constitution Requirements

- Use N-layer architecture: controller, service, domain, repository, dto,
  exception, and logging packages.
- Expose endpoints with explicit `/api/v{major}/...` versioning.
- Add unit tests for service/domain behavior and functional tests for HTTP
  workflows for every feature.
- Keep routine operational logs out of business logic; use centralized AOP
  logging.
- Follow SOLID, DRY, and YAGNI. These constraints are non-negotiable.
