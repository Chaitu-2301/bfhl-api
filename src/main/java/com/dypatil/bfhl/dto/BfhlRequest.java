package com.dypatil.bfhl.dto;

import jakarta.validation.constraints.NotNull;
import java.util.List;

public class BfhlRequest {

    @NotNull(message = "Data cannot be null")
    private List<String> data;

    // Getter
    public List<String> getData() {
        return data;
    }

    // Setter
    public void setData(List<String> data) {
        this.data = data;
    }
}