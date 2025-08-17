package com.example.schoolmanagmentsoftware.DTO;

import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AddressDTO {

    @Id
    private Integer Teacher_id;
    @NotBlank(message = "area is required")
    @Size(min = 2, max = 100, message = "area length must be between 2 and 100")
    private String area;

    @NotBlank(message = "street is required")
    @Size(min = 2, max = 120, message = "street length must be between 2 and 120")
    private String street;

    @NotNull(message = "buildingNumber is required")
    @Positive(message = "buildingNumber must be a positive number")
    @Max(value = 99999, message = "buildingNumber must be <= 99999")
    private Integer buildingNumber;
}
