package dev.said.gcp.dto.response;

import dev.said.gcp.constants.enums.DocumentType;
import dev.said.gcp.constants.enums.Gender;
import lombok.Builder;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Builder
public record UserResponseDto(
    Long id,
    String firstName,
    String lastName,
    String middleName,
    String address,
    String phone,
    String email,
    String pinfl,
    LocalDate birthDate,
    Gender gender,
    DocumentType documentType,
    String photoUrl,
    LocalDateTime issuedDate,
    LocalDateTime expiryDate,
    String citizenship,
    LocalDateTime createdAt,
    LocalDateTime updatedAt,
    boolean isActive

) {
}
