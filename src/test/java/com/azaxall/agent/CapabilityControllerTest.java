package com.azaxall.agent;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class CapabilityControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void listsTheRequestedAgentCapabilityAreas() throws Exception {
        mockMvc.perform(get("/api/capabilities"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(14)))
                .andExpect(jsonPath("$[*].id", hasItem("app-development")))
                .andExpect(jsonPath("$[*].id", hasItem("security-review")))
                .andExpect(jsonPath("$[*].id", hasItem("video-summary")))
                .andExpect(jsonPath("$[*].id", hasItem("voice")))
                .andExpect(jsonPath("$[*].id", hasItem("mcp")))
                .andExpect(jsonPath("$[*].id", hasItem("jira")))
                .andExpect(jsonPath("$[*].status", hasItem("planned")));
    }
}
