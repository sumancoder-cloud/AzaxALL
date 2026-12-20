package com.azaxall.agent;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CapabilityCatalog {
    private final List<AgentCapability> capabilities = List.of(
            new AgentCapability("app-development", "Build", "App development",
                    "Plan and build application projects.", "planned"),
            new AgentCapability("website-development", "Build", "Website development",
                    "Create and iterate on websites.", "planned"),
            new AgentCapability("code-analysis", "Engineering", "Code analysis",
                    "Understand code structure and explain implementation details.", "planned"),
            new AgentCapability("debugging", "Engineering", "Debugging and fixes",
                    "Investigate failures and prepare focused fixes.", "planned"),
            new AgentCapability("test-generation", "Engineering", "Test generation",
                    "Generate targeted unit and integration test cases.", "planned"),
            new AgentCapability("automation-testing", "Engineering", "Automation testing",
                    "Run and report repeatable application checks.", "planned"),
            new AgentCapability("security-review", "Engineering", "Security review",
                    "Identify security risks and recommend mitigations.", "planned"),
            new AgentCapability("video-summary", "Productivity", "Video summaries",
                    "Turn video content into concise summaries and key points.", "planned"),
            new AgentCapability("presentations", "Productivity", "Presentations",
                    "Draft structured presentation content.", "planned"),
            new AgentCapability("student-assistance", "Productivity", "Student assistance",
                    "Support learning with explanations and study materials.", "planned"),
            new AgentCapability("voice", "Interaction", "Voice interaction",
                    "Enable hands-free, conversational assistant workflows.", "planned"),
            new AgentCapability("mcp", "Integrations", "MCP servers",
                    "Connect agent workflows to Model Context Protocol servers.", "planned"),
            new AgentCapability("jira", "Integrations", "Jira",
                    "Bring issue tracking context into assistant workflows.", "planned"),
            new AgentCapability("external-tools", "Integrations", "External tools",
                    "Connect approved third-party tools through extensible adapters.", "planned")
    );

    public List<AgentCapability> getCapabilities() {
        return capabilities;
    }
}
