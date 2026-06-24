package com.bfhl.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

/**
 * Request DTO for POST /bfhl endpoint.
 */
@Data
public class BfhlRequest {

    @NotNull(message = "data field is required")
    @JsonProperty("data")
    private List<String> data;
}
