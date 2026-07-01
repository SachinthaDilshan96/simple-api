package com.sachintha.api.serviceImpl;

import com.sachintha.api.dtos.response.HelloResponse;
import com.sachintha.api.exception.InvalidInputException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class SayHelloServiceImplTest {

    private SayHelloServiceImpl sayHelloService;

    @BeforeEach
    void setUp() {
        // instantiate the test class with service layer to be tested
        sayHelloService = new SayHelloServiceImpl();
    }

    @Nested
    @DisplayName("Tests for Valid names - should return greeting")
    class ValidNames {

        @Test
        @DisplayName("Name starting with 'A' should return greeting")
        void givenNameStartingWithA_shouldReturnGreeting() {
            HelloResponse response = sayHelloService.sayHello("alice");
            assertThat(response.getMessage()).isEqualTo("Hello Alice");
        }

        @Test
        @DisplayName("Name starting with 'M' (boundary) should return greeting")
        void givenNameStartingWithM_shouldReturnGreeting() {
            HelloResponse response = sayHelloService.sayHello("mike");
            assertThat(response.getMessage()).isEqualTo("Hello Mike");
        }

        @Test
        @DisplayName("Uppercase name should return properly formatted greeting")
        void givenUppercaseName_shouldReturnFormattedGreeting() {
            HelloResponse response = sayHelloService.sayHello("ALICE");
            assertThat(response.getMessage()).isEqualTo("Hello Alice");
        }

        @Test
        @DisplayName("Mixed case name should return properly formatted greeting")
        void givenMixedCaseName_shouldReturnFormattedGreeting() {
            HelloResponse response = sayHelloService.sayHello("aLiCe");
            assertThat(response.getMessage()).isEqualTo("Hello Alice");
        }

        @Test
        @DisplayName("Name with leading/trailing spaces should be trimmed and return greeting")
        void givenNameWithSpaces_shouldTrimAndReturnGreeting() {
            HelloResponse response = sayHelloService.sayHello("  alice  ");
            assertThat(response.getMessage()).isEqualTo("Hello Alice");
        }
    }

    @Nested
    @DisplayName("Tests for Invalid names - should throw InvalidInputException")
    class InvalidNames {

        @Test
        @DisplayName("Name starting with 'N' (boundary) should throw exception")
        void givenNameStartingWithN_shouldThrowException() {
            assertThatThrownBy(() -> sayHelloService.sayHello("nancy"))
                    .isInstanceOf(InvalidInputException.class)
                    .hasMessage("Invalid Input");
        }

        @Test
        @DisplayName("Name starting with 'Z' should throw exception")
        void givenNameStartingWithZ_shouldThrowException() {
            assertThatThrownBy(() -> sayHelloService.sayHello("zebra"))
                    .isInstanceOf(InvalidInputException.class)
                    .hasMessage("Invalid Input");
        }

        @Test
        @DisplayName("Name in between N-Z should throw exception")
        void givenNameInBetweenNAndZ_shouldThrowException() {
            assertThatThrownBy(() -> sayHelloService.sayHello("thomas"))
                    .isInstanceOf(InvalidInputException.class)
                    .hasMessage("Invalid Input");
        }

        @Test
        @DisplayName("Null name should throw exception")
        void givenNullName_shouldThrowException() {
            assertThatThrownBy(() -> sayHelloService.sayHello(null))
                    .isInstanceOf(InvalidInputException.class)
                    .hasMessage("Invalid Input");
        }

        @Test
        @DisplayName("Empty name should throw exception")
        void givenEmptyName_shouldThrowException() {
            assertThatThrownBy(() -> sayHelloService.sayHello(""))
                    .isInstanceOf(InvalidInputException.class)
                    .hasMessage("Invalid Input");
        }

        @Test
        @DisplayName("Whitespace only name should throw exception")
        void givenWhitespaceOnlyName_shouldThrowException() {
            assertThatThrownBy(() -> sayHelloService.sayHello("   "))
                    .isInstanceOf(InvalidInputException.class)
                    .hasMessage("Invalid Input");
        }

        @Test
        @DisplayName("Name starting with a digit should throw exception")
        void givenNameStartingWithDigit_shouldThrowException() {
            assertThatThrownBy(() -> sayHelloService.sayHello("1alice"))
                    .isInstanceOf(InvalidInputException.class)
                    .hasMessage("Invalid Input");
        }

        @Test
        @DisplayName("Name starting with a special character should throw exception")
        void givenNameStartingWithSpecialChar_shouldThrowException() {
            assertThatThrownBy(() -> sayHelloService.sayHello("@alice"))
                    .isInstanceOf(InvalidInputException.class)
                    .hasMessage("Invalid Input");
        }
    }


}
