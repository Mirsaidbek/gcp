package dev.said.gcp.exception;

import dev.said.gcp.constants.enums.ErrorType;
import org.springframework.http.HttpStatus;

public class UserNotFoundException extends ApplicationException {

    public UserNotFoundException(String message) {
        super(10111, message, ErrorType.INTERNAL, HttpStatus.NOT_FOUND);
    }
}
