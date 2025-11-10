package com.wire;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * Just making sure that Spring is autoscanning components correctly
 */
@RestController
@RequestMapping("/api")
public class DemoController {

    @GetMapping("/demo")
    public Map<String, Object> getDemoData() {
        return Map.of(
            "message", "Hello from Wire Spring Boot Demo!",
            "status", "success",
            "data", List.of(
                Map.of("id", 1, "name", "Demo Item 1"),
                Map.of("id", 2, "name", "Demo Item 2"),
                Map.of("id", 3, "name", "Demo Item 3")
            )
        );
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP");
    }
}
