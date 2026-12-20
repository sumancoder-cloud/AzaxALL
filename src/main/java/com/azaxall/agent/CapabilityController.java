package com.azaxall.agent;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class CapabilityController {
    private final CapabilityCatalog catalog;

    public CapabilityController(CapabilityCatalog catalog) {
        this.catalog = catalog;
    }

    @GetMapping("/capabilities")
    public List<AgentCapability> getCapabilities() {
        return catalog.getCapabilities();
    }
}
