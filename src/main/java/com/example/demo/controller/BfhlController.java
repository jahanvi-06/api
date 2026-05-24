package com.example.demo.controller;

import com.example.demo.dto.BfhlRequest;
import com.example.demo.dto.BfhlResponse;
import com.example.demo.service.BfhlService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * REST Controller that exposes the /bfhl endpoint.
 */
@RestController
@RequestMapping("/bfhl")
public class BfhlController {

    private final BfhlService bfhlService;

    // Constructor injection — preferred over @Autowired on a field
    public BfhlController(BfhlService bfhlService) {
        this.bfhlService = bfhlService;
    }

    /**
     * POST /bfhl
     * Accepts a JSON body with a "data" array and returns separated numbers and alphabets.
     */
    @PostMapping
    public ResponseEntity<?> handlePost(@RequestBody BfhlRequest request) {
        try {
            BfhlResponse response = bfhlService.process(request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            // Return a structured error response instead of a stack trace
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of(
                            "is_success", false,
                            "error", "An unexpected error occurred: " + e.getMessage()
                    ));
        }
    }
}
