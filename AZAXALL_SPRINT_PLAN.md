# AzaxALL — Sprint-by-Sprint Build Plan

This is the delivery schedule for building AzaxALL in small, working
increments. It expands the product direction in
[AZAXALL_PROJECT_PLAN.md](./AZAXALL_PROJECT_PLAN.md) into sprint goals,
day-by-day implementation tasks, and acceptance checkpoints.

## How to use this plan

- The baseline is **14 two-week sprints**, 10 working days per sprint (about
  28 calendar weeks). This is an estimate, not a deadline. Adjust the dates to
  the team's availability and actual progress.
- Finish the sprint goal before moving on. If a day takes longer, move later
  tasks; do not skip tests or security checks to preserve the calendar.
- Each day has a project deliverable. Build it, verify it, and record the
  resulting code or product decision. Learn the necessary concepts while
  completing that task; there is no separate learning-only track.
- Keep each change small, reviewable, and integrated with the working product.
- Microservices are an explicit project goal. Build the first task service,
  then add independently runnable services at the planned boundaries. Use
  Docker Compose for development; do not create services without clear
  responsibilities.
- Use synthetic/sample projects and media during development. Do not upload
  confidential data to a model or service until its data handling is understood.
- Never let an AI-generated plan, project file, MCP tool, or voice transcript
  grant itself permission. User approval and server-side authorization decide
  what actions are allowed.
- Each sprint's Day 10 is an integrated demo, regression check, and sprint
  acceptance review.

## Daily delivery routine

For each task:

1. **Build:** implement the day's feature or project decision in the product.
2. **Integrate:** connect it to the existing UI, API, worker, or storage path.
3. **Verify:** run focused automated tests and exercise the user flow.
4. **Finish:** fix regressions, update directly related documentation, and
   record the completed deliverable.

Understanding the code is part of building it, not a separate deliverable.

## Current execution status

**Sprint 1: complete.** The MVP is local-first Windows desktop; the project
repository and Java 21 Spring Boot service starter are initialized; the initial
task API contract and local-only configuration are recorded; the packaged
backend passed its context-load test and returned `UP` from
`http://127.0.0.1:8080/actuator/health`.

The codebase currently has one starter service. Sprint 2 builds the Task
Service; Sprint 3 adds a separate API Gateway and a Compose-based local
microservices environment.

The workspace path contains Japanese characters, so Maven commands in this
environment must be run through a temporary ASCII drive mapping as described
in the root README.

## Sprint 1 — Product boundaries and development foundation

**Goal:** make the project decisions and establish a reproducible local
development environment.

| Day | Build / project task | Checkpoint |
|---|---|---|
| 1 | Finalize the MVP user, first workflow, supported operating mode, and explicit out-of-scope actions. | Product decisions and MVP acceptance criteria are recorded. |
| 2 | Set up the agreed JDK and create the initial Java application entry point. | The application compiles and runs from the command line. |
| 3 | Initialize the project repository, ignore generated files, and add a safe branch/change workflow. | No build output, local secrets, or machine-specific files are tracked. |
| 4 | Create the Maven project structure, dependency configuration, and repeatable build commands. | A clean command-line build succeeds. |
| 5 | Define the desktop-to-backend API boundary and add an example request/response contract. | The initial API contract is recorded and versioned. |
| 6 | Generate and configure the Spring Boot backend skeleton. | Backend starts locally without IDE-only setup. |
| 7 | Add the default local service configuration and keep future credentials outside source control. | Service binds only to loopback; no credentials are committed. |
| 8 | Add the first automated JUnit test and wire it into the normal build. | The test runs with the standard Maven test command. |
| 9 | Add the project README with prerequisites, setup, run, and test instructions. | A clean checkout can be built using the README. |
| 10 | Integrate the setup, run a clean build, and review the MVP decisions against the project plan. | Sprint 1 demo passes; open product decisions are recorded. |

## Sprint 2 — Task Service API and domain

**Goal:** turn the starter backend into the first independently runnable
service, with a clear task API and lifecycle.

| Day | Build / project task | Checkpoint |
|---|---|---|
| 1 | Verify the existing Actuator health endpoint and restrict it to the loopback service. | Health returns `UP`; no other Actuator endpoints are exposed. |
| 2 | Define task creation and response DTOs without exposing persistence internals. | API types have stable, documented fields. |
| 3 | Validate task input and return consistent client errors for invalid requests. | Invalid requests produce predictable responses. |
| 4 | Implement task statuses and allowed lifecycle transitions. | Unit tests reject invalid transitions. |
| 5 | Implement a task service that owns business rules separately from HTTP controllers. | Core task rules are testable without an HTTP server. |
| 6 | Add create-task and get-task endpoints with stable task identifiers. | Valid create/read flow works through HTTP. |
| 7 | Add centralized exception handling and consistent API error responses. | Tests cover validation and not-found behavior. |
| 8 | Add API integration tests for routes, request validation, and status codes. | API tests run with the normal build. |
| 9 | Add request/task correlation to logs while excluding prompts and secrets. | Logs support tracing without exposing sensitive content. |
| 10 | Integrate the endpoint, service, and lifecycle flow; run the full backend test suite. | Sprint 2 demo and passing test report. |

## Sprint 3 — Persistence and microservices foundation

**Goal:** make the Task Service durable, then add a separate API Gateway and
local multi-service development environment.

| Day | Build / project task | Checkpoint |
|---|---|---|
| 1 | Define service boundaries, API ownership, and data ownership for the Task Service and API Gateway. | A service diagram shows responsibilities and allowed calls. |
| 2 | Move the starter backend into the `task-service` project boundary and keep it independently runnable. | Task Service builds and starts without the Gateway. |
| 3 | Define the Task Service database schema, constraints, and migration strategy. | Task data has a single owning service. |
| 4 | Add PostgreSQL and the initial task schema migration to local development. | A clean database can be created from migrations. |
| 5 | Persist task creation and retrieval through the Task Service repository. | Repository behavior is covered by tests. |
| 6 | Persist task lifecycle changes and protect against conflicting updates. | Invalid transitions and stale updates are rejected. |
| 7 | Add an independent API Gateway Spring Boot application with its own health endpoint. | Gateway starts and reports health independently. |
| 8 | Route the desktop-facing task API through the Gateway to the Task Service using a versioned HTTP contract. | Gateway-to-service request and error mapping are integration-tested. |
| 9 | Add Docker Compose for Gateway, Task Service, and database with health checks and service-name discovery. | All services start locally without hard-coded container IPs. |
| 10 | Run the full create/read task flow through the Gateway and document safe local startup/reset. | Sprint 3 demo verifies independent services, persistence, and failure reporting. |

## Sprint 4 — Desktop shell and accessible task flow

**Goal:** let a user interact with the backend through a simple desktop UI.

| Day | Build / project task | Checkpoint |
|---|---|---|
| 1 | Create the JavaFX desktop shell and app navigation structure. | Desktop app launches and closes cleanly. |
| 2 | Build a plain-language task input screen with clear empty and submit states. | Input and submit behavior are understandable. |
| 3 | Connect the desktop app asynchronously to the API Gateway, not directly to internal services. | UI remains responsive and internal service addresses stay private. |
| 4 | Add task submission and progress/status display. | A created task appears with its current status. |
| 5 | Display connection, validation, and server failures in clear user-facing language. | Failure is not presented as success. |
| 6 | Add task history and a task detail screen. | User can reopen a task and understand its status. |
| 7 | Add keyboard navigation, visible focus, and accessible labels to the core flow. | Core flow works without a mouse. |
| 8 | Add loading, empty, cancel, and retry states where supported by the API. | No indefinite spinner; cancellation is clear. |
| 9 | Add UI tests or a small manual test checklist for the core flow. | A repeatable test covers submit → status → result/error. |
| 10 | Demo the end-to-end desktop task flow and incorporate the first nontechnical-user feedback. | Record confusing language and prioritized usability changes. |

## Sprint 5 — Identity, authorization, and privacy foundations

**Goal:** establish ownership boundaries before adding valuable user data or
external integrations.

| Day | Build / project task | Checkpoint |
|---|---|---|
| 1 | Map identity, authorization, and task ownership across the API Gateway and internal services. | Written access rules specify who can access each task. |
| 2 | Implement the local MVP identity/session model and service-to-service trust boundary. | Desktop users can only access their own tasks. |
| 3 | Add the selected authentication approach at the Gateway and propagate identity safely. | Unauthenticated requests are rejected where required. |
| 4 | Enforce task ownership in service/API access, not only in the desktop UI. | Tests prove one user cannot access another user's task. |
| 5 | Add safe secret configuration for local services and document developer setup. | No real credential appears in source control or test fixtures. |
| 6 | Define data categories and retention for prompts, task metadata, uploads, and audit events. | User-facing privacy/retention text matches actual behavior. |
| 7 | Add safe audit events for approvals and task transitions. | Audit captures actor/action/result, not raw sensitive content. |
| 8 | Add authorization and input-validation tests across Gateway-to-service calls. | Security tests cover allowed and denied cases. |
| 9 | Review logs, error responses, and desktop storage for accidental sensitive data. | Remove or redact sensitive values from diagnostic paths. |
| 10 | Verify the threat model and demo authorization boundaries across the running services. | Sprint 5 security checklist is complete for the current scope. |

## Sprint 6 — Independent Model Gateway service

**Goal:** build a separately deployable Model Gateway service for model calls,
without giving it project or execution tools yet.

| Day | Build / project task | Checkpoint |
|---|---|---|
| 1 | Compare candidate provider APIs, data policies, latency, limits, and cost for the initial integration. | Choose a provider for a limited development trial; record trade-offs. |
| 2 | Define the Model Gateway's versioned request/response contract and provider-neutral interface. | Other services do not depend directly on a provider SDK. |
| 3 | Add a deterministic fake model implementation for tests. | Tests run without network access or paid API calls. |
| 4 | Add provider configuration via secret/environment management. | Missing or invalid configuration fails clearly. |
| 5 | Add one provider adapter and a bounded plain-text request. | A manually approved development request returns a response. |
| 6 | Add timeout, bounded retry, and provider error handling. | Timeouts and provider errors are visible and tested. |
| 7 | Add streaming response support only if the chosen UI/API stack supports it cleanly. | Partial output and interrupted requests are handled safely. |
| 8 | Add usage/cost metadata and per-task limits. | A task stops or asks for guidance at its configured budget. |
| 9 | Test prompt injection handling with hostile text in sample user content. | Untrusted content cannot change server-side policy. |
| 10 | Integrate the Model Gateway with the API Gateway/task flow and review representative outputs. | Save a small evaluation set and note known weaknesses. |

## Sprint 7 — Agent Orchestrator service, plans, and approvals

**Goal:** implement bounded task workflows in an independent Agent Orchestrator
service, separate from the desktop Gateway and model provider adapter.

| Day | Build / project task | Checkpoint |
|---|---|---|
| 1 | Implement the Orchestrator's task state machine and validate permitted transitions. | Every transition has an allowed source and destination. |
| 2 | Define a structured plan format: goal, steps, required tools, and expected effects. | Plan format is validated and does not itself grant authority. |
| 3 | Implement plan creation and display without tool execution. | User can review, edit, or cancel a plan. |
| 4 | Implement approval records bound to a specific action and task version. | Approval cannot be reused for a different action. |
| 5 | Add task budgets: max duration, model calls, and tool calls. | Exceeding a budget stops safely with a clear reason. |
| 6 | Add cancellation and cooperative stop signals. | Cancelled tasks do not start subsequent steps. |
| 7 | Define a server-side tool registry with schemas and authorization checks. | Unknown or unauthorized tools are denied before execution. |
| 8 | Add progress events and status updates for the desktop UI. | Progress is useful without leaking sensitive content. |
| 9 | Test approval, cancellation, limits, and model-generated invalid plans. | All denied/invalid paths have focused tests. |
| 10 | Demo a plan-only task and explain why plan approval differs from tool permission. | Sprint 7 orchestration gate passes. |

## Sprint 8 — Workspace Analysis service

**Goal:** build an independently testable Workspace Analysis service that
inspects an authorized project without changing it or executing code.

| Day | Build / project task | Checkpoint |
|---|---|---|
| 1 | Define project-selection UX and supported project roots. | User knows exactly which directory is selected. |
| 2 | Implement normalized-path and root-boundary checks for every project file access. | Attempts to escape the selected root are rejected. |
| 3 | Handle symlinks, ignored folders, hidden files, and file-size limits. | Scanner does not follow paths outside the allowed root. |
| 4 | Add file-type and text/binary detection. | Unsupported and oversized files are skipped with an explanation. |
| 5 | Build a project inventory and basic language/build-file identification. | Inventory is deterministic and bounded. |
| 6 | Add selective file reading and context-size limits. | Only relevant, permitted files enter model context. |
| 7 | Add a project structure explanation grounded in file references. | Findings refer to files that actually exist in the selected project. |
| 8 | Add a plain-language error/explanation workflow for pasted logs. | The response separates observed facts from hypotheses. |
| 9 | Test path traversal, symlink, large-file, binary, and secret-redaction cases. | Boundary tests pass; no project writes occur. |
| 10 | Demo review on a synthetic sample project to both technical and nontechnical users. | Collect comprehension feedback and revise wording. |

## Sprint 9 — Isolated Execution Worker and defensive checks

**Goal:** run approved checks in an isolated worker service with strict
containment and explicit approval.

| Day | Build / project task | Checkpoint |
|---|---|---|
| 1 | Define supported test/build commands for the first project types. Avoid arbitrary model-supplied commands. | Allowlist and unsupported-command behavior are documented. |
| 2 | Implement the command runner using validated project roots and fixed command profiles. | Runner accepts only a validated project root and command profile. |
| 3 | Add explicit preview and approval for a selected test command. | User sees command, directory, and expected effects before approval. |
| 4 | Add time, memory, output-size, and process limits. | A hung or noisy test is terminated with a clear result. |
| 5 | Add isolation appropriate to the deployment (for example, disposable container/worker). | Tests do not inherit broad host credentials or unrestricted access. |
| 6 | Capture exit code, bounded stdout/stderr, duration, and cancellation state. | Results distinguish pass, fail, timeout, and not-run. |
| 7 | Add defensive static-analysis/dependency-check adapters for one supported stack. | Findings include tool/version and evidence; no automatic fix is applied. |
| 8 | Add security/configuration checks for a small, defined set of project files. | Findings are framed as checks performed, not a guarantee of security. |
| 9 | Test malicious scripts, denied commands, timeouts, oversized output, and cancellation in an isolated fixture. | Execution boundaries work under adversarial test cases. |
| 10 | Demo the full approval → test → evidence flow; review all commands and permissions. | No command runs without the required approval. |

## Sprint 10 — Test generation and reviewable fixes

**Goal:** make useful changes while keeping the user in control.

| Day | Build / project task | Checkpoint |
|---|---|---|
| 1 | Define what a generated test must include: target behavior, assumptions, and limitations. | Test proposals are tied to an observed function or defect. |
| 2 | Generate a test proposal for a small synthetic example, initially without writing it. | User can inspect and reject the proposed test. |
| 3 | Add a patch/diff data model and validate paths remain inside the selected project. | Malformed/out-of-root patches are rejected. |
| 4 | Add diff preview in the desktop app. | User can see all changed files and line changes. |
| 5 | Add explicit approval to apply a proposed patch. | No file changes occur before approval. |
| 6 | Apply approved patches through a controlled patch mechanism; keep backups or a recoverable diff. | Patch failure does not leave a success-shaped task result. |
| 7 | Run relevant tests only after the configured approval; associate results with the patch revision. | Test report says exactly which change was tested. |
| 8 | Add post-change review: summarize changed files, risks, and failed checks. | User gets a readable explanation and technical details. |
| 9 | Test rejected approval, stale project state, malformed diff, and patch failure. | Rejection leaves files untouched; stale changes require re-review. |
| 10 | Demo issue → proposed test/fix → diff → approval → verification. | First coding-assistant vertical slice is usable end-to-end. |

## Sprint 11 — Evaluation, reliability, accessibility, and beta readiness

**Goal:** establish evidence that the first workflow behaves consistently.

| Day | Build / project task | Checkpoint |
|---|---|---|
| 1 | Build a permissioned evaluation set for project explanation, tests, and proposed fixes. | Each case has an expected outcome and scoring rubric. |
| 2 | Automate evaluation runs using the fake model and carefully selected live cases. | Regression tests do not require a paid model call by default. |
| 3 | Track latency, failure rate, usage, and cost without storing sensitive content. | Metrics can be inspected by workflow and release. |
| 4 | Add health checks and dependency readiness. | Unavailable dependencies are reported accurately. |
| 5 | Review retries, idempotency, job recovery, and duplicate requests. | Retrying a request does not accidentally repeat an external action. |
| 6 | Run accessibility checks: keyboard, focus, scaling, text clarity, and screen reader basics. | Fix high-impact blockers in the main workflow. |
| 7 | Test task cancellation and shutdown/restart during work. | Tasks end in a truthful recoverable state. |
| 8 | Run dependency and configuration scans; triage findings. | No unresolved critical issue is accepted without explicit risk decision. |
| 9 | Conduct a private-beta walkthrough with representative user skill levels. | Record blockers, confusion, and feature requests separately. |
| 10 | Demo, review metrics, and decide whether the coding workflow is ready for limited beta. | Beta gate is evidence-based; defer features if core flow is weak. |

## Sprint 12 — Media Processing service and study workflow

**Goal:** build a separate Media Processing service that handles user-approved
uploads asynchronously and produces source-linked study materials.

| Day | Build / project task | Checkpoint |
|---|---|---|
| 1 | Select initial supported formats, size/duration limits, processing provider, and retention policy. | Data flow and deletion behavior are documented before uploads are enabled. |
| 2 | Add upload authorization, MIME/type validation, size limits, and private storage. | Unauthenticated, invalid, and oversized uploads are rejected. |
| 3 | Add asynchronous job creation, status, progress, failure, and cancellation. | Upload request returns a job ID; processing is not tied to the HTTP request. |
| 4 | Add audio extraction/transcription adapter using a fake implementation in tests. | Pipeline tests run without sending real media externally. |
| 5 | Add one real transcription provider only after its data terms are reviewed. | Provider errors and unsupported media are reported explicitly. |
| 6 | Preserve timestamps and segment references in transcript storage. | Transcript segments map back to source time. |
| 7 | Generate a source-grounded summary and chapter list. | Summary claims can be traced to transcript timestamps. |
| 8 | Generate a slide outline as a separate user-requested output step. | Slides do not silently appear or claim unsupported details. |
| 9 | Implement upload and derived-artifact deletion; test expiry and failure cleanup. | Deletion covers original and derived media under the documented policy. |
| 10 | Demo upload → progress → transcript → timestamped summary → slide outline → delete. | Study workflow passes privacy and user-comprehension checks. |

## Sprint 13 — Integration service for MCP and Jira

**Goal:** build an Integration service for a small number of explicitly
approved MCP and Jira tools with least privilege.

| Day | Build / project task | Checkpoint |
|---|---|---|
| 1 | Define AzaxALL's MCP host/client/server boundaries and integration trust rules. | Document which side owns model access, tools, credentials, and approval. |
| 2 | Define trusted server registration and per-server connection settings. | Unknown servers are not connected automatically. |
| 3 | Add MCP discovery with tool schemas and human-readable descriptions. | Discovered tools remain unavailable until policy allows them. |
| 4 | Add tool allowlisting, input validation, timeouts, and output limits. | Malformed or unauthorized calls are denied server-side. |
| 5 | Add audit and approval requirements to each tool's declared effect. | Read and write actions have distinct permissions. |
| 6 | Add a read-only Jira connection for a narrowly defined search/summarize use case. | User can verify which Jira account/project was accessed. |
| 7 | Add an action draft (for example, proposed issue update) without sending it. | User can edit or discard the draft. |
| 8 | Add one confirmed write action only if authorization and audit tests pass. | Action-specific confirmation is required immediately before execution. |
| 9 | Test revoked credentials, server errors, prompt injection in tool output, and duplicate actions. | Failures do not trigger unintended retries or writes. |
| 10 | Demo MCP/Jira with a test account and minimal permissions. | Integration is disabled by default until the user configures it. |

## Sprint 14 — Voice, packaging, and limited release

**Goal:** add voice as another interface to the same controls and package the
desktop client plus its local services for a limited Windows release.

| Day | Build / project task | Checkpoint |
|---|---|---|
| 1 | Choose speech recognition/synthesis options and assess data handling. | Voice privacy and microphone permission are documented. |
| 2 | Add explicit microphone start/stop and transcript preview. | No background recording; user can inspect or discard transcription. |
| 3 | Send confirmed voice input through the existing task workflow. | Voice does not receive additional tools or permissions. |
| 4 | Add spoken responses and text transcript/captions. | User can use the product without audio output. |
| 5 | Add interruption and cancellation during speech and agent work. | Stop controls interrupt the relevant operation promptly. |
| 6 | Implement context-bound voice confirmation for one consequential action. | Ambiguous/stale “yes” never approves a different action. |
| 7 | Package the desktop app and local service runtime for Windows; do not require end users to operate Docker. | Installer can install, launch, stop, update, and uninstall the complete product in a clean test VM. |
| 8 | Write user onboarding, supported-feature list, privacy/retention details, and troubleshooting steps. | A new user understands setup and limitations before uploading data. |
| 9 | Run release checks: clean install, upgrade, permissions, deletion, accessibility, regression, and recovery. | Release checklist is complete; critical blockers stop release. |
| 10 | Run a limited beta review and prioritize fixes from evidence. | Decide whether to release, extend beta, or return to an earlier sprint. |

## Definition of done for every daily task

A daily task is done only when:

- The code or documentation change is small enough to explain.
- Relevant tests or checks have been run and their result recorded.
- Errors and unsupported cases are reported honestly.
- No unrelated user changes or files have been overwritten.
- Any user-visible behavior is understandable to a nontechnical user.
- Security-sensitive behavior has a test for both allowed and denied cases.

## Definition of done for the project beta

A user from a supported skill level can describe a supported task in everyday
language, understand the proposed plan, approve or decline consequential
actions, and receive a useful result with evidence. Project boundaries, budgets,
cancellation, retention, deletion, accessibility, and error reporting are
verified. The system does not silently change files or external systems.

## Decisions that may change the schedule

Before starting the affected sprint, settle these decisions:

- Cloud-hosted versus local-first deployment and supported Windows versions.
- Initial model provider, data terms, budget, and whether local models are needed.
- First supported programming languages, test runners, and static-analysis tools.
- Authentication needs for the first release.
- Supported video formats, upload limits, storage region, and retention period.
- MCP server trust model and the exact Jira actions required.
- Speech services, offline expectations, and microphone privacy requirements.

Do not train a general-purpose model as part of this schedule. First measure
whether prompting, retrieval, model choice, and workflow improvements meet the
product's quality goals. Fine-tuning or self-hosting is a later, evidence-based
decision.
