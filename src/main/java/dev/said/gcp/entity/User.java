package dev.said.gcp.entity;

import dev.said.gcp.constants.enums.DocumentType;
import dev.said.gcp.constants.enums.Gender;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class User extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(nullable = false)
    String firstName;

    @Column(nullable = false)
    String lastName;

    @Column(nullable = false)
    String middleName;

    @Column(nullable = false)
    String address;

    @Column(nullable = false)
    String phone;

    @Column(nullable = false, unique = true)
    String email;

    @Column(unique = true, nullable = false)
    String pinfl;

    @Column(nullable = false)
    LocalDate birthDate; // we can get age using it

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    Gender gender;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    DocumentType documentType;

    @Column(nullable = false)
    String photoUrl;

    @Column(nullable = false)
    LocalDateTime issuedDate;

    @Column(nullable = false)
    LocalDateTime expiryDate;

    @Column(nullable = false)
    String citizenship;
}
