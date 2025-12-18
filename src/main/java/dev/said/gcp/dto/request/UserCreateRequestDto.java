package dev.said.gcp.dto.request;

import dev.said.gcp.constants.enums.DocumentType;
import dev.said.gcp.constants.enums.Gender;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Builder
public record UserCreateRequestDto(

    @NotBlank(message = "First name is required")
    @Size(max = 100)
    String firstName,

    @NotBlank(message = "Last name is required")
    @Size(max = 100)
    String lastName,

    @NotBlank(message = "Middle name is required")
    @Size(max = 100)
    String middleName,

    @NotBlank(message = "Address is required")
    @Size(max = 255)
    String address,

    @NotBlank(message = "Phone is required")
    String phone,

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    String email,

    @NotBlank(message = "PINFL is required")
    @Size(min = 14, max = 14, message = "PINFL must be 14 digits")
    String pinfl,

    @NotNull(message = "Birth date is required")
    LocalDate birthDate,

    @NotNull(message = "Gender is required")
    Gender gender, // it is enum

    @NotNull(message = "Document type is required")
    DocumentType documentType, // enum

//    @NotBlank(message = "Photo is required")
    String photoUrl,

    @NotNull(message = "Issued date is required")
    LocalDateTime issuedDate,

    @NotNull(message = "Expiry date is required")
    LocalDateTime expiryDate,
    String citizenship

) {
}
