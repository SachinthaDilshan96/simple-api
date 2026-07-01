package com.sachintha.api.dtos.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Schema(description = "Success response containing the greeting message")
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class HelloResponse {
    private String message;
}
