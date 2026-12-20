# AzaxALL

AzaxALL is the starting point for a Java-based AI desktop-agent workspace. This first increment provides a Spring Boot service and a responsive capability dashboard, organizing the requested workflows across building, engineering, productivity, voice interaction, and integrations.

The capability catalog is intentionally marked **planned**. The project currently does not execute AI tasks or connect to a model, voice provider, MCP server, Jira, or external tools. Those require provider choices, credentials, permission boundaries, and dedicated adapters; the dashboard does not imply they are already connected.

## Run locally

Requires Java 17 and Maven.

```sh
mvn spring-boot:run
```

Open [http://localhost:8080](http://localhost:8080). The capability service is available at `GET /api/capabilities`.

Run the focused API test with:

```sh
mvn test
```

## Initial architecture

The Spring Boot application exposes the capability catalog as a small service boundary. The catalog and dashboard provide an initial product surface; AI orchestration, voice, developer tooling, media workflows, and external integrations should be implemented as separate adapters/services with explicit configuration and access controls.
