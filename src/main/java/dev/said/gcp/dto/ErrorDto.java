package dev.said.gcp.dto;

import dev.said.gcp.constants.enums.ErrorType;
import lombok.Builder;

import java.util.List;

@Builder
public record ErrorDto(
    int code,
    String message,
    ErrorType type,
    List<String> validationErrors
) {
}
