package com.sachintha.api.controller;

import com.sachintha.api.dtos.response.HelloResponse;
import com.sachintha.api.exception.InvalidInputException;
import com.sachintha.api.service.SayHelloService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(SayHelloController.class)
public class SayHelloControllerTest {
    @Autowired
    private MockMvc mockMvc;

    // Mock the service
    @MockitoBean
    private SayHelloService sayHelloService;

    private static final String URL = "/api/v1/simple-api/hello-world";

    @Nested
    @DisplayName("GET /hello-world - valid requests")
    class ValidRequests {

        @Test
        @DisplayName("A Valid name should return 200 with greeting message")
        void giveNameStartingWithA_shouldReturn200WithGreeting() throws Exception {
            when(sayHelloService.sayHello("alice"))
                    .thenReturn(new HelloResponse("Hello Alice"));

            mockMvc.perform(get(URL).param("name", "alice"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.message").value("Hello Alice"));
        }

        @Test
        @DisplayName("A Valid name should return 200 with greeting message")
        void givenNameInBetweenAAndM_shouldReturn200WithGreeting() throws Exception {
            when(sayHelloService.sayHello("jack"))
                    .thenReturn(new HelloResponse("Hello Jack"));

            mockMvc.perform(get(URL).param("name", "jack"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.message").value("Hello Jack"));
        }

        @Test
        @DisplayName("Name starting with M (boundary) should return 200")
        void givenNameStartingWithM_shouldReturn200() throws Exception {
            when(sayHelloService.sayHello("mike"))
                    .thenReturn(new HelloResponse("Hello Mike"));

            mockMvc.perform(get(URL).param("name", "mike"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.message").value("Hello Mike"));
        }
    }

    @Nested
    @DisplayName("GET /hello-world - invalid requests")
    class InvalidRequests {

        @Test
        @DisplayName("Name starting with N (boundary) should return 400")
        void givenNameStartingWithN_shouldReturn400() throws Exception {
            when(sayHelloService.sayHello("nancy"))
                    .thenThrow(new InvalidInputException("Invalid Input"));

            mockMvc.perform(get(URL).param("name", "nancy"))
                    .andExpect(status().isBadRequest())
                    .andExpect(jsonPath("$.message").value("Invalid Input"))
                    .andExpect(jsonPath("$.status").value(400))
                    .andExpect(jsonPath("$.error").value("Bad Request"))
                    .andExpect(jsonPath("$.path").value(URL))
                    .andExpect(jsonPath("$.timestamp").exists());
        }

        @Test
        @DisplayName("Name in between N and Z should return 400")
        void givenNameInBetweenNAndZ_shouldReturn400() throws Exception {
            when(sayHelloService.sayHello("tom"))
                    .thenThrow(new InvalidInputException("Invalid Input"));

            mockMvc.perform(get(URL).param("name", "tom"))
                    .andExpect(status().isBadRequest())
                    .andExpect(jsonPath("$.message").value("Invalid Input"))
                    .andExpect(jsonPath("$.status").value(400))
                    .andExpect(jsonPath("$.error").value("Bad Request"))
                    .andExpect(jsonPath("$.path").value(URL))
                    .andExpect(jsonPath("$.timestamp").exists());
        }

        @Test
        @DisplayName("Missing name param should return 400")
        void givenMissingName_shouldReturn400() throws Exception {
            when(sayHelloService.sayHello(null))
                    .thenThrow(new InvalidInputException("Invalid Input"));

            mockMvc.perform(get(URL))
                    .andExpect(status().isBadRequest())
                    .andExpect(jsonPath("$.message").value("Invalid Input"))
                    .andExpect(jsonPath("$.status").value(400));
        }

        @Test
        @DisplayName("Empty name param should return 400")
        void givenEmptyName_shouldReturn400() throws Exception {
            when(sayHelloService.sayHello(""))
                    .thenThrow(new InvalidInputException("Invalid Input"));

            mockMvc.perform(get(URL).param("name", ""))
                    .andExpect(status().isBadRequest())
                    .andExpect(jsonPath("$.message").value("Invalid Input"))
                    .andExpect(jsonPath("$.status").value(400));
        }

        @Test
        @DisplayName("Name starting with a digit should return 400")
        void givenNameStartingWithDigit_shouldReturn400() throws Exception {
            when(sayHelloService.sayHello("1alice"))
                    .thenThrow(new InvalidInputException("Invalid Input"));

            mockMvc.perform(get(URL).param("name", "1alice"))
                    .andExpect(status().isBadRequest())
                    .andExpect(jsonPath("$.message").value("Invalid Input"))
                    .andExpect(jsonPath("$.status").value(400));
        }
    }

}
