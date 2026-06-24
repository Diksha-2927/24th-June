package com.bfhl.service;

import com.bfhl.dto.BfhlRequest;
import com.bfhl.dto.BfhlResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of {@link BfhlService} containing all BFHL business logic.
 */
@Service
public class BfhlServiceImpl implements BfhlService {

    /**
     * User ID in the format: full_name_ddmmyyyy (all lowercase).
     * Configure in application.properties via bfhl.user-id
     */
    @Value("${bfhl.user-id:john_doe_17091999}")
    private String userId;

    @Value("${bfhl.email:john@xyz.com}")
    private String email;

    @Value("${bfhl.roll-number:ABCD123}")
    private String rollNumber;

    @Override
    public BfhlResponse processData(BfhlRequest request) {
        List<String> data = request.getData();

        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        long numericSum = 0;

        // StringBuilder to collect all individual alphabetical chars (for concat_string)
        StringBuilder allAlphaChars = new StringBuilder();

        for (String element : data) {
            if (isNumeric(element)) {
                long num = Long.parseLong(element);
                numericSum += num;
                if (num % 2 == 0) {
                    evenNumbers.add(element);
                } else {
                    oddNumbers.add(element);
                }
            } else if (isAlphabetic(element)) {
                // Store the element as uppercase in alphabets array
                alphabets.add(element.toUpperCase());
                // Collect each individual character for concat_string
                for (char c : element.toCharArray()) {
                    allAlphaChars.append(c);
                }
            } else {
                // Special character element
                specialCharacters.add(element);
            }
        }

        // Build concat_string:
        // 1. Take all collected alpha chars
        // 2. Reverse the string
        // 3. Apply alternating caps starting with uppercase
        String concatString = buildConcatString(allAlphaChars.toString());

        return BfhlResponse.builder()
                .isSuccess(true)
                .userId(userId)
                .email(email)
                .rollNumber(rollNumber)
                .oddNumbers(oddNumbers)
                .evenNumbers(evenNumbers)
                .alphabets(alphabets)
                .specialCharacters(specialCharacters)
                .sum(String.valueOf(numericSum))
                .concatString(concatString)
                .build();
    }

    /**
     * Check whether a string represents an integer (positive or negative).
     */
    private boolean isNumeric(String s) {
        if (s == null || s.isEmpty()) return false;
        try {
            Long.parseLong(s);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Check whether every character in the string is an ASCII letter.
     */
    private boolean isAlphabetic(String s) {
        if (s == null || s.isEmpty()) return false;
        for (char c : s.toCharArray()) {
            if (!Character.isLetter(c)) return false;
        }
        return true;
    }

    /**
     * Build the concat_string:
     * <ol>
     *   <li>Reverse the concatenated alphabetical characters.</li>
     *   <li>Apply alternating case starting with uppercase for index 0.</li>
     * </ol>
     *
     * Example: "AABCDDOE" → reversed "EODDCBAA" → alternating "EoDdCbAa"
     */
    private String buildConcatString(String allAlpha) {
        if (allAlpha.isEmpty()) return "";

        // Reverse the string
        String reversed = new StringBuilder(allAlpha).reverse().toString();

        // Apply alternating caps (uppercase for even indices, lowercase for odd)
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < reversed.length(); i++) {
            char c = reversed.charAt(i);
            if (i % 2 == 0) {
                result.append(Character.toUpperCase(c));
            } else {
                result.append(Character.toLowerCase(c));
            }
        }
        return result.toString();
    }
}
