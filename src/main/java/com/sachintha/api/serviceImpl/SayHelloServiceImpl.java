package com.sachintha.api.serviceImpl;

import com.sachintha.api.dtos.response.HelloResponse;
import com.sachintha.api.exception.InvalidInputException;
import com.sachintha.api.service.SayHelloService;
import org.springframework.stereotype.Service;

@Service
public class SayHelloServiceImpl implements SayHelloService {

    @Override
    public HelloResponse sayHello(String name) {
        validateName(name);
        return new HelloResponse(String.format("Hello %s", formatName(name)));
    }

    // validate the name parameter
    private void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidInputException("Invalid Input");
        }
        String trimmed = name.trim();
        char first = Character.toUpperCase(trimmed.charAt(0));
        if (!Character.isLetter(first)) {
            throw new InvalidInputException("Invalid Input");
        }
        // Rule : the first letter must be in A-M range
        if (first >= 'N' && first <= 'Z') {
            throw new InvalidInputException("Invalid Input");
        }
    }

    private String formatName(String name) {
        String trimmed = name.trim();
        return Character.toUpperCase(trimmed.charAt(0))
                + trimmed.substring(1).toLowerCase();
    }
}
