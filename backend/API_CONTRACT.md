# Initial Task API Contract

This is the planned local API boundary for the first project-review workflow.
The task endpoints will be implemented in Sprint 2.

## Base URL

`http://127.0.0.1:8080/api/v1`

The backend listens only on loopback. A task request must not provide an
arbitrary filesystem path. Project access will be bound to a directory selected
and authorized through the desktop application.

## Create a task

`POST /tasks`

Request:

```json
{
  "goal": "Explain the structure of this project"
}
```

Accepted response (`202 Accepted`):

```json
{
  "id": "task identifier",
  "status": "created",
  "createdAt": "ISO-8601 timestamp"
}
```

## Read task status

`GET /tasks/{taskId}`

Response:

```json
{
  "id": "task identifier",
  "status": "created",
  "createdAt": "ISO-8601 timestamp",
  "updatedAt": "ISO-8601 timestamp"
}
```

Task statuses will follow the project lifecycle: `created`, `clarifying`,
`planned`, `awaiting_approval`, `running`, `verifying`, `completed`,
`cancelled`, `failed`, or `needs_attention`.

## Errors

Invalid input, missing tasks, and unavailable services must return a non-success
HTTP status with a consistent error response. Responses must not include
stack traces, secrets, or local filesystem paths.
