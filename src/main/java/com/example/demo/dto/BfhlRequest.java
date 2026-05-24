package com.example.demo.dto;

import java.util.List;

/**
 * Request DTO for the /bfhl endpoint.
 * Expects a JSON body like: { "data": ["A", "1", "334", "4", "R"] }
 */
public class BfhlRequest {

    private List<String> data;

    public List<String> getData() {
        return data;
    }

    public void setData(List<String> data) {
        this.data = data;
    }
}
