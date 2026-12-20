# AzaxALL AI Agent — Project Plan

## 1. Product vision

Build a desktop AI assistant that helps people with different levels of technical
experience complete useful work through plain-language conversation. Intended
users include students, teachers, software professionals, and people who do not
know how to code.

The assistant should be approachable for everyday tasks and provide technical
detail when requested. It must explain what it plans to do, request approval
before consequential actions, show evidence for its results, and stop safely
when a task is complete, cancelled, or reaches its limits.

## 2. Product principles

1. **Useful to beginners:** accept ordinary language, explain jargon, and ask
   focused follow-up questions.
2. **Progressive detail:** show a plain-language result first; let users inspect
   technical findings, source references, diffs, and logs.
3. **User control:** preview and approve file changes and external side effects.
4. **Evidence over confidence:** distinguish verified results from suggestions
   and clearly report work that could not be completed.
5. **Privacy by design:** explain where data is processed, how long it is kept,
   and how users can delete it.
6. **Authorized use only:** operate on projects, accounts, and content the user
   is allowed to access.
7. **One permission model:** text, voice, integrations, and background jobs use
   the same authorization and approval rules.
8. **Microservices are an explicit project goal:** build independently runnable
   Spring Boot services progressively so the product and its contributors learn
   service boundaries, contracts, resilience, and operations. Keep the service
   count deliberate; do not create a service without a clear responsibility.

## 3. Initial target users and jobs

| User | Example job |
|---|---|
| Student | Summarize an uploaded lecture, make a study guide, or draft a slide outline |
| Teacher or professor | Prepare lesson materials and review source-grounded summaries |
| Non-programmer | Ask what a project or technical error means in plain language |
| Software professional | Review an authorized project, generate tests, and inspect proposed fixes |
| Team member | Summarize or draft updates for an approved Jira workflow |

Users should be able to choose a simple or detailed response style regardless of
their role.

## 4. Scope and release strategy

### First usable release (MVP)

Build a desktop client and backend that can:

- Accept a plain-language request and ask clarifying questions when required.
- Connect to one model provider through a provider-independent model interface.
- Analyze a user-selected project or uploaded text-based document.
- Explain project structure and relevant errors in plain language.
- Run existing tests only with explicit user approval.
- Propose a code change as a reviewable diff; never silently apply it.
- Show evidence, test output, limitations, and a task history.
- Cancel work and enforce time, tool-call, and cost limits.

### Later releases

1. Generate tests and propose reviewed fixes.
2. Process video/audio asynchronously into transcripts, timestamps, summaries,
   chapter lists, study guides, and slide outlines.
3. Add MCP tool connections and a limited Jira integration.
4. Add voice input/output, interruption, and spoken confirmation flows.
5. Evaluate optional local model support and advanced automation.

### Explicitly out of scope for the first release

- Training a foundation model from scratch.
- Unrestricted autonomous computer control or arbitrary shell access.
- Automatically changing or deploying user projects without review.
- Connecting to every external tool or supporting every file/media format.
- Claiming comprehensive security coverage or perfect test coverage.

## 5. User experience and agent workflow

### Main interaction

1. User chooses a task type or describes a goal in their own words.
2. Agent identifies the request, context, and missing information.
3. Agent explains a plan, including files/tools/actions it expects to use.
4. User approves, edits, or cancels meaningful actions.
5. Agent uses only authorized tools and reports progress.
6. Agent checks results and presents a plain-language summary with evidence.
7. Agent stops on completion, cancellation, or a configured limit.

### Approval levels

- **Read-only actions:** may proceed when the user has selected the project or
  content and the requested analysis is clear.
- **Local execution:** ask before running tests, scripts, or other project
  commands; show the command and working directory.
- **Local changes:** show a diff and require approval before applying it.
- **External or consequential actions:** require explicit, action-specific
  confirmation before creating/updating Jira issues, sending content, committing,
  pushing, deleting, or deploying.
- **Sensitive data:** do not expose secrets in prompts, logs, summaries, or
  generated patches; redact and report suspected secret exposure.

Voice commands follow the same levels. A voice response such as “yes” must be
bound to a clearly stated pending action and expire if the context changes.

## 6. Proposed technical architecture

### Target service architecture

Microservices are part of the planned product and learning outcomes, not a
maybe-later refactor. The current `backend/` scaffold is the starting point for
the first task service. Add independently runnable Spring Boot services as their
workflows arrive, with explicit APIs, service-owned data, health checks, and
automated contract/integration tests.

Use Docker Compose as the initial developer environment for running the local
service set. The desktop product should remain approachable for nontechnical
users; selecting and validating a packaged local runtime that does not require
users to operate Docker is a release-phase task. Any project content sent to an
external model must be disclosed and approved.

```text
JavaFX desktop client (local-first)
  ├── Chat, task status, upload, settings
  ├── Project selection and approval dialogs
  └── Diff, evidence, and result views
          │ loopback HTTP / streaming
          ▼
API Gateway service
  └── Agent Orchestrator service
       ├── Task service ───────── service-owned task data
       ├── Model Gateway service ─ approved model-provider calls
       ├── Workspace Analysis ──── selected-project read access
       ├── Execution Worker ────── isolated, approved commands
       ├── Media Processing ────── asynchronous upload jobs
       └── Integration service ─── approved MCP / Jira connections
               ├── service-owned PostgreSQL databases/schemas
               ├── event broker for asynchronous work
               ├── private object storage for media/artifacts
               └── shared observability with request/task correlation
```

### Suggested technology choices

Choose versions and hosting after checking compatibility and operational needs.

- **Services:** Java and Spring Boot; Spring AI may be evaluated for model/tool
  abstractions and MCP integration.
- **Service development:** separate Maven builds, Dockerfiles, and Docker
  Compose for local development; verify Spring Cloud compatibility before
  choosing gateway or resilience libraries.
- **Desktop:** JavaFX packaged for Windows using `jpackage`; keep UI and agent
  orchestration separate.
- **Persistence:** PostgreSQL with clear service ownership; begin with separate
  databases or schemas on one local server if that keeps development simple.
- **Service communication:** versioned HTTP APIs for request/response work and
  a message broker for asynchronous media and execution jobs when those
  workflows are implemented.
- **Search/retrieval:** add vector search only after a retrieval requirement is
  validated.
- **Uploads:** private object storage with encryption, size/type limits, expiry,
  and deletion support.
- **Long-running jobs:** a queue and worker model for video and other lengthy
  tasks; begin with the simplest operationally supportable option.
- **Observability:** structured logs, metrics, traces, and audit events, with
  secrets and sensitive content excluded or redacted.

### Planned service responsibilities

1. **API Gateway:** desktop-facing API, authentication boundary, request limits,
   and routing to authorized services.
2. **Agent Orchestrator:** task plans, approvals, state transitions, budgets,
   cancellation, and progress coordination.
3. **Task Service:** durable task metadata, status, history, and task API.
4. **Model Gateway:** provider adapters, model selection, timeouts, usage
   tracking, and data redaction.
5. **Workspace Analysis:** selected-project discovery, safe file access,
   indexing, and source-grounded findings.
6. **Execution Worker:** approved, isolated test and analysis commands with
   resource limits and result capture.
7. **Media Processing:** upload validation, asynchronous audio/video processing,
   transcripts, timestamps, summaries, and study artifacts.
8. **Integration Service:** allowlisted MCP servers and narrowly scoped Jira
   operations.
9. **Voice interface:** initially a desktop capability using the same
   authorization and orchestration path; split into a service only if a clear
   deployment or scaling need emerges.

### Microservice patterns to implement deliberately

- Bounded contexts, independently runnable services, and service-owned data.
- API Gateway routing and versioned service contracts.
- Container-based local service discovery and configuration.
- Timeouts, bounded retries, idempotency, and circuit breaking for remote calls.
- Asynchronous jobs and events, with an outbox/idempotency strategy where
  reliable event delivery is needed.
- Workflow/saga-style coordination for long-running tasks; no distributed
  database transactions.
- Correlation IDs, distributed traces, metrics, health checks, and graceful
  shutdown.
- Contract tests and failure-mode tests across service boundaries.

Introduce these patterns in stages and explain their operational costs as part
of each sprint's acceptance review.

## 7. Data and task lifecycle

### Task state model

`created → clarifying → planned → awaiting_approval → running → verifying →
completed`

Terminal alternatives include `cancelled`, `failed`, and `needs_attention`.
Every state transition should be validated and visible to the user.

### Retention

- Define retention periods before collecting real user uploads.
- Show retention and deletion controls in the product.
- Delete uploaded objects and associated derived artifacts when requested,
  subject to clearly disclosed legal or operational constraints.
- Avoid keeping raw prompts, source files, transcripts, or model outputs in
  diagnostic logs.
- Keep audit records limited to what is needed to explain and secure actions.

### Knowledge and memory

- Separate temporary task context from saved user preferences.
- Ask before saving durable memory about the user or a project.
- Let users view, edit, and delete saved memory.
- Do not use uploads or conversations for model training without explicit,
  informed opt-in and an appropriate data-rights basis.

## 8. Security, privacy, and reliability requirements

### Security controls

- Authenticate users and authorize every task and integration operation.
- Protect secrets with a dedicated secret-management mechanism; never commit
  credentials.
- Treat prompts, files, web pages, transcripts, and tool outputs as untrusted
  data. Do not let instructions found in them override system policies or grant
  permissions.
- Restrict project access to the selected workspace. Prevent path traversal,
  symlink escape, and unintended access to neighboring files.
- Run approved commands in an isolated, resource-limited environment with
  explicit working directories, timeouts, and network restrictions.
- Use least-privilege credentials for MCP/Jira; allowlist tools and validate
  their inputs and outputs.
- Require confirmation for destructive, externally visible, or irreversible
  actions.
- Encrypt sensitive data in transit and at rest; apply upload scanning and
  limits appropriate to the deployment.
- Use dependency scanning, static analysis, secure configuration review, and
  security tests as development checks.

### Reliability controls

- Use timeouts, bounded retries, idempotency where appropriate, and clear error
  reporting.
- Make long jobs resumable or safely retryable; show progress and cancellation.
- Keep model calls and tool execution within explicit cost and time budgets.
- Avoid success-shaped fallbacks: report partial completion and unavailable
  checks honestly.
- Back up durable data and test restoration before production use.
- Define service health checks, alerts, and an incident response process before
  a broad public release.

## 9. Quality strategy and acceptance measures

Create a small, version-controlled evaluation set from representative,
permissioned examples. Measure the product, not just model fluency.

### Core measures

- Task completion and user-rated usefulness by workflow and user skill level.
- Factual support: findings link to relevant files, test output, or media
  timestamps.
- Coding workflow: generated changes apply cleanly; relevant tests pass; no
  unapproved files change.
- Tool safety: unauthorized tools are rejected and approval gates are respected.
- Media workflow: transcript and summary quality, timestamp usefulness, and
  upload deletion correctness.
- Reliability: job success/failure rate, cancellation behavior, latency, and
  recoverability.
- Cost: model and processing cost per completed task.
- Accessibility: keyboard-only use, screen-reader checks, readable language,
  captions/transcripts, and adjustable text.

### Release gates

- Unit and integration tests pass.
- Authorization and approval tests cover allowed and denied actions.
- No critical unresolved security issues in the release checks.
- Data deletion and retention behavior is verified.
- A beta group including non-programmers and technical users can complete the
  core flows without staff intervention.
- Known limitations and supported formats are documented in the product.

## 10. Phased roadmap

The schedule below is an initial planning estimate, not a delivery guarantee.
A solo developer should expect to reduce scope or extend the schedule; a team
can run some work in parallel after interfaces and ownership are agreed.

| Phase | Indicative timing | Deliverables and exit criteria |
|---|---:|---|
| 0. Discovery | Weeks 1–2 | Interview representative users; choose first workflow; define supported OS, privacy mode, threat model, and MVP acceptance criteria |
| 1. Product foundation | Weeks 3–5 | Task service, API Gateway service, Docker Compose development environment, service contracts, task model, health checks, and integration tests |
| 2. Model and conversation | Weeks 6–8 | Independently runnable Model Gateway service, streaming chat, usage limits, task history, and safe prompt/context handling |
| 3. Project review MVP | Weeks 9–12 | Workspace Analysis and Execution Worker services, user-selected project review, evidence, approved test runs, cancellation, and logs |
| 4. Proposed changes | Weeks 13–15 | Patch generation, diff viewer, approval flow, isolated execution, focused tests and regression evaluation |
| 5. Hardening and private beta | Weeks 16–18 | Threat-model checks, accessibility pass, reliability metrics, installer, onboarding, retention/deletion, feedback loop |
| 6. Study/media workflow | Weeks 19–22 | Independently runnable Media Processing service; asynchronous upload, transcription, timestamped study outputs, deletion, and progress reporting |
| 7. MCP and Jira | Weeks 23–25 | Independently runnable Integration service; approved MCP connections and a small read-first Jira feature set with audited, confirmed writes |
| 8. Voice and expansion | Weeks 26–28+ | Speech input/output, interruption, context-bound approvals; evaluate beta results before adding more tools or workflows |

Do not begin the next major workflow merely because a calendar date arrives.
Proceed when the current phase passes its acceptance criteria and user testing
shows the experience is understandable.

## 11. Initial backlog

### Product discovery

- [x] Select the first primary workflow: explain an authorized project and run
  existing tests only after approval.
- [ ] Select supported Windows versions.
- [ ] Interview students, educators, nontechnical users, and developers.
- [x] Choose a local-first Windows desktop MVP with the Spring Boot service
  running on the user's computer.
- [ ] Define data-processing, retention, deletion, and model-provider policies.
- [ ] Write a threat model and identify actions that always require confirmation.

### Engineering foundation

- [ ] Create backend and desktop application skeletons with reproducible builds.
- [ ] Define task state transitions and authorization boundaries.
- [ ] Define model-provider, tool, and background-job interfaces.
- [ ] Add structured errors, audit events, metrics, and redaction rules.
- [ ] Establish unit, integration, and end-to-end test conventions.

### First product workflow

- [ ] Build onboarding and a plain-language task entry point.
- [ ] Let users select an authorized project and explain the access boundary.
- [ ] Provide project explanation with file-based evidence.
- [ ] Add approved execution of existing tests with limits and visible output.
- [ ] Show proposed patches as diffs and require explicit application approval.
- [ ] Add task cancellation, history, and clear partial-failure reporting.

### Follow-on workflows

- [ ] Add upload and asynchronous media processing with progress and deletion.
- [ ] Add source-linked study summaries and slide outlines.
- [ ] Add least-privilege MCP connections and narrow Jira operations.
- [ ] Add voice as an alternative interface to the same agent workflow.

## 12. Key risks and mitigations

| Risk | Mitigation |
|---|---|
| Scope grows into an unfinishable “agent that does everything” | Ship one validated workflow at a time; make expansion depend on user evidence |
| Model gives incorrect or unsupported findings | Require evidence, verification steps, uncertainty disclosure, and regression evaluations |
| Malicious instructions appear in project files or media | Treat content as untrusted; keep policy and authorization outside model-controlled content |
| Agent damages a project or runs unsafe code | Isolate execution, limit resources, show commands/diffs, and require approval |
| Uploads or source code are mishandled | Minimize retention, encrypt, disclose processing, restrict access, and test deletion |
| MCP or Jira grants excessive access | Allowlist servers/tools, use least privilege, audit calls, and gate writes |
| Costs or latency become unpredictable | Set per-task budgets, track usage, bound retries, and support cancellation |
| Beginners cannot understand technical results | Test with nontechnical users; provide plain-language summaries with optional details |
| Microservices add operational overhead | Build service boundaries progressively for the explicit learning goal; use Compose locally, contract tests, and a small set of independently deployable services |

## 13. Decisions and current status

### Decided for the MVP

1. **Operating mode:** local-first Windows desktop app; the Spring Boot service
   runs on the user's computer.
2. **First workflow:** explain an authorized project and run its existing tests
   only after explicit approval.
3. **Audience:** provide a plain-language default for beginners, with optional
   technical detail for experienced users.
4. **Action policy:** show proposed changes for review and require approval
   before applying changes or performing consequential actions.

### Still to decide

1. Which model provider(s) and data-processing terms are acceptable? Project
   content sent to an external model must be disclosed and consented to.
2. Which project languages, test runners, and file formats are supported first?
3. Which Windows versions should the desktop installer support?
4. What upload size, supported media formats, and retention period will apply?
5. Which Jira operations are needed for the initial integration?
6. What user accounts, regions, and accessibility requirements are in scope?
7. Which open-source license and contribution/security governance should apply
   before the project is publicly released for contributions?

## 14. Immediate next steps

1. Resolve the remaining decisions in Section 13 as their implementation phase
   approaches.
2. Build the first workflow: explain an authorized project, run existing tests
   only after approval, and present evidence.
3. Turn the MVP and security requirements into testable acceptance criteria.
4. Select the initial deployment model and model provider based on privacy,
   budget, and user needs.
5. Create the application skeleton and implement the task/approval state model
   before adding broad tool access.
6. Test early prototypes with both nontechnical and technical users.

## 15. Definition of success for the first public beta

A new user can describe a supported task in ordinary language, understand the
agent's proposed plan, approve or decline consequential actions, and receive a
useful result with verifiable evidence. The agent respects project boundaries,
reports failures honestly, supports cancellation, and does not change files or
external systems without the required approval.
