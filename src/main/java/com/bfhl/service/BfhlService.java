package com.bfhl.service;

import com.bfhl.dto.BfhlRequest;
import com.bfhl.dto.BfhlResponse;

/**
 * Service interface for BFHL business logic.
 */
public interface BfhlService {

    /**
     * Process the input data array and return categorized results.
     *
     * @param request the incoming request containing the data array
     * @return the processed response with categorized values
     */
    BfhlResponse processData(BfhlRequest request);
}
