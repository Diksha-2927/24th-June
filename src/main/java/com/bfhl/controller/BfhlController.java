package com.bfhl.controller;

import com.bfhl.dto.BfhlRequest;
import com.bfhl.dto.BfhlResponse;
import com.bfhl.service.BfhlService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller exposing the BFHL endpoints.
 *
 * <ul>
 *   <li>POST /bfhl  — process an array of strings</li>
 *   <li>GET  /health — health check</li>
 * </ul>
 */
@RestController
@CrossOrigin(origins = "*")
public class BfhlController {

    private final BfhlService bfhlService;

    public BfhlController(BfhlService bfhlService) {
        this.bfhlService = bfhlService;
    }

    /**
     * POST /bfhl
     * Accepts a JSON body with a {@code data} array and returns categorised results.
     *
     * @param request validated request body
     * @return 200 OK with {@link BfhlResponse}
     */
    @PostMapping("/bfhl")
    public ResponseEntity<BfhlResponse> processBfhl(@Valid @RequestBody BfhlRequest request) {
        BfhlResponse response = bfhlService.processData(request);
        return ResponseEntity.ok(response);
    }

    /**
     * GET /health
     * Simple health-check endpoint returning HTTP 200.
     *
     * @return 200 OK with a status string
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("{\"status\":\"UP\"}");
    }
}
