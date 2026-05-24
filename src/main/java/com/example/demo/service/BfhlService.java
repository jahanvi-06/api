package com.example.demo.service;

import com.example.demo.dto.BfhlRequest;
import com.example.demo.dto.BfhlResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Service class that contains the core business logic:
 * - Separates numbers from alphabets in the input list.
 * - Builds and returns the BfhlResponse.
 */
@Service
public class BfhlService {

    // ── Hardcoded user details (replace with your own) ────────────────────────
    private static final String USER_ID     = "Jahanvi Patidar";
    private static final String EMAIL       = "jahanvipatidar231044@acropolis.in";
    private static final String ROLL_NUMBER = "0827CY231030";

    /**
     * Processes the incoming request and separates numbers from alphabets.
     *
     * @param request the incoming request containing the data array
     * @return a fully populated BfhlResponse
     */
    public BfhlResponse process(BfhlRequest request) {

        List<String> numbers   = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();

        if (request.getData() != null) {
            for (String item : request.getData()) {
                if (item == null || item.isBlank()) {
                    continue; // skip null / empty entries
                }

                if (isNumber(item)) {
                    numbers.add(item);
                } else if (isAlphabet(item)) {
                    alphabets.add(item);
                }
                // items that are neither (e.g. special chars) are ignored
            }
        }

        return new BfhlResponse(true, USER_ID, EMAIL, ROLL_NUMBER, numbers, alphabets);
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    /**
     * Returns true if the string represents a valid integer or decimal number.
     */
    private boolean isNumber(String value) {
        try {
            Double.parseDouble(value);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Returns true if the string contains only alphabetic characters (A-Z, a-z).
     */
    private boolean isAlphabet(String value) {
        return value.matches("[a-zA-Z]+");
    }
}
