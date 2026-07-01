package com.sachintha.api.controller;

import com.sachintha.api.dtos.response.ErrorResponse;
import com.sachintha.api.dtos.response.HelloResponse;
import com.sachintha.api.service.SayHelloService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/v1/simple-api")
@Tag(name = "Say Hello Controller", description = "API for greeting users based on their name")
public class SayHelloController {

    private final SayHelloService sayHelloService;

    @GetMapping(path = "/hello-world")
    @Operation(summary = "Get a greeting message",
            description = "Returns a greeting if the name starts with A–M/a-m, or an error if it starts with N–Z/n-z"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Valid name - first letter is between A/a and M/m",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = HelloResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid name - if the first letter is between N/n and Z/z, name is missing, or name is empty",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class)
                    )
            )
    })
    public ResponseEntity<HelloResponse> helloWorld(
            @Parameter(description = "The name to greet", example = "Alice")
            @RequestParam(required = false) String name
    ) {
        return ResponseEntity.ok(sayHelloService.sayHello(name));
    }

}
