package com.clinic.backend.dto.specialty;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SpecialtyRequest {

    @NotBlank(message = "Specialty name must not be blank") // Validates that the field is not null and not just whitespace
    @Size(max = 100, message = "Specialty name must not exceed 100 characters")
    private String name;

    private String description;

    private String iconUrl;
}
