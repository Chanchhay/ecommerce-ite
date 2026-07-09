package co.istad.ecommerce.features.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank(message = "username cannot be empty")
        @Size(min = 3, max = 255)
        String username,

        @NotBlank(message = "password cannot be empty")
        @Size(min = 8, max = 255)
        String password,

        @NotBlank(message = "username cannot be empty")
        @Size(min = 8, max = 255)
        String confirmPassword,

        @NotBlank(message = "email cannot be empty")
        @Email
        String email,
        @NotBlank(message = "firstname cannot be empty")
        String firstName,
        @NotBlank(message = "lastname cannot be empty")
        String lastName,

        @NotBlank
        String phoneNumber
) {
}
