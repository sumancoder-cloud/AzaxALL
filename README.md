# AzaxALL

![Status: early development](https://img.shields.io/badge/status-early%20development-orange)
![Java 21](https://img.shields.io/badge/Java-21-blue)
![Spring Boot](https://img.shields.io/badge/backend-Spring%20Boot-green)
![Microservices roadmap](https://img.shields.io/badge/architecture-microservices%20roadmap-purple)

**AzaxALL is an early-stage, local-first AI assistant project for Windows.**
The goal is to make useful AI workflows approachable to students, educators,
software professionals, and people who do not know how to code—while keeping
users informed and in control.

The project is being built incrementally. Today it contains a Java 21 Spring
Boot backend starter and project plans; the AI workflows and desktop application
described below are goals, not implemented features.

## Project vision

AzaxALL aims to help users understand a goal, plan the work, get approval for
meaningful actions, use authorized tools, verify results, and explain what
happened in plain language. Users should be able to inspect technical details
and evidence when they want them.

Planned workflows include:

- Explain an authorized software project and its errors.
- Generate tests, run existing tests with approval, and propose reviewable fixes.
- Turn uploaded lectures into transcripts, timestamped summaries, chapters, and
  slide outlines.
- Connect to approved tools such as MCP servers and Jira.
- Add voice input and spoken responses using the same permissions as typed
  requests.

These are roadmap items. AzaxALL does not yet include a model connection,
project scanner, test runner, media pipeline, integrations, voice interface,
or desktop UI.

## Principles

- **User control:** explain plans and request approval before consequential
  actions, including running commands, changing files, or using external tools.
- **Evidence over confidence:** distinguish verified results from suggestions
  and report limitations and failures clearly.
- **Accessible by default:** use plain language first and make technical detail
  available on request.
- **Privacy by design:** disclose where data is processed and provide retention
  and deletion controls for future uploads.
- **Authorized use:** work only with projects, accounts, and content the user
  is allowed to access.
- **One permission model:** voice, integrations, and background tasks must use
  the same authorization rules as text requests.
- **Microservices as a deliberate goal:** build independently runnable Spring
  Boot services where clear boundaries help; avoid splitting services without
  a defined responsibility.

## Architecture direction

The current backend is a single Spring Boot starter. The target architecture
introduces services incrementally, with Docker Compose planned for local
development. A packaged Windows runtime that is simple for nontechnical users
is a later release concern; users should not need to operate Docker to use the
finished desktop product.

```text
JavaFX desktop client (planned)
             |
             v
API Gateway (planned)
             |
             v
Agent Orchestrator (planned)
   ├── Task Service
   ├── Model Gateway
   ├── Workspace Analysis
   ├── Execution Worker
   ├── Media Processing
   └── Integration Service (MCP / Jira)
```

| Component | Responsibility | Current status |
|---|---|---|
| Backend starter | Java 21 / Spring Boot app, local configuration, health endpoint | Implemented foundation |
| Task Service | Task API, lifecycle, history, and persistence | Planned; first service API is next |
| API Gateway | Desktop-facing API and routing to internal services | Planned |
| Agent Orchestrator | Plans, approvals, progress, cancellation, and limits | Planned |
| Model Gateway | Provider adapters, model calls, and data handling | Planned |
| Workspace Analysis | Read-only access to a user-selected project | Planned |
| Execution Worker | Isolated, approved test and analysis commands | Planned |
| Media Processing | Asynchronous video/audio study workflows | Planned |
| Integration Service | Allowlisted MCP and scoped Jira operations | Planned |
| Desktop client | Accessible Windows interface, intended with JavaFX | Planned |

As the architecture grows, the project plans to introduce versioned service
contracts, service-owned data, health checks, timeouts, bounded retries,
idempotency, asynchronous jobs, observability, and contract/integration tests.
The [project plan](./AZAXALL_PROJECT_PLAN.md) describes the boundaries and
tradeoffs; the [sprint plan](./AZAXALL_SPRINT_PLAN.md) lays out the build
sequence.

## Current status and roadmap

**Sprint 1 is complete:** the repository has a Java 21 Spring Boot starter,
Maven Wrapper, loopback-only service configuration, an initial API contract,
and a passing context-load test. The packaged application was also verified
against its local health endpoint.

Next milestones:

1. Implement and test the Task Service API and task lifecycle.
2. Add persistence, an independent API Gateway, and a Docker Compose
   development environment.
3. Build the desktop task flow and accessible approval experience.
4. Add the Model Gateway and permissioned project-analysis workflow.
5. Add approved test execution, reviewed fixes, study media, integrations, and
   voice in later stages.

The full daily deliverables and acceptance checks are in
[AZAXALL_SPRINT_PLAN.md](./AZAXALL_SPRINT_PLAN.md).

## Build and run the backend

### Requirements

- Windows 10 or 11
- JDK 21
- Git

The Maven Wrapper downloads the configured Maven distribution; a separate Maven
installation is not required.

From the repository root:

```powershell
Set-Location .\backend
.\mvnw.cmd test
```

To start the service:

```powershell
.\mvnw.cmd spring-boot:run
```

The backend binds to `127.0.0.1`. Its health endpoint is
`http://127.0.0.1:8080/actuator/health`. The task API described in
[`backend/API_CONTRACT.md`](./backend/API_CONTRACT.md) is not implemented yet.

### Windows paths containing non-ASCII characters

In the development environment used for this project, Maven may fail when run
directly from a workspace path containing Japanese characters. If that occurs
and drive `Z:` is unused, map the repository to a temporary ASCII drive:

```powershell
$repo = (Get-Location).Path
subst Z: $repo
Set-Location Z:\backend
.\mvnw.cmd test
Set-Location $repo
subst Z: /D
```

## Safety and privacy direction

The product is designed to explain its intended actions and obtain approval
before consequential work. Project access should be limited to a directory the
user selects. Future command execution should be isolated and explicitly
approved. External model processing, integrations, and upload retention must
be disclosed and controllable. Voice must not bypass these safeguards.

The current starter does not yet implement these workflows; this section
describes requirements for future development, not existing protections in an
AI agent.

## Contributing

AzaxALL is being prepared for open-source development, and collaboration is
welcome as the project takes shape. Start with the project and sprint plans,
then open an issue to discuss a significant feature or architectural change.
Keep contributions focused, include tests for behavior changes, and document
user-visible behavior and limitations.

**License status: not selected.** There is no `LICENSE` file yet, so the
project is not currently licensed for reuse or redistribution. A license and
contribution guidelines must be added before the project can make a formal
open-source release.
