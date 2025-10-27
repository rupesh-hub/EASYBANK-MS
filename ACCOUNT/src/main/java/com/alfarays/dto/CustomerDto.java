package com.alfarays.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Schema(
        name="Customer",
        description = ""
)
public class CustomerDto {

    @NotEmpty(message="Name can not be null or empty.")
    @Size(min = 5, max=30, message = "The length of the customer nane should be between 5 or 30")
    @Schema(
            description = "Name of the customer", example="Easy Bank"
    )
    private String name;

    @NotEmpty(message = "Email can not be null or empty.")
    @Email(message="Email address must be valid.")
    private String email;

    @NotEmpty
    @Pattern(regexp = "(^$|[0-9]{10})", message="mobile number must be 10 digits.")
    private String mobile;

    @Schema(
            description = ""
    )
    private AccountsDto accountsDto;

}
