package com.alfarays.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class AccountsDto {

    //@Pattern(regexp = "(^$|[0-9]{10})", message="Account number number must be 10 digits.")
    @NotEmpty(message = "Account number can not be null or empty.")
    private Long accountNumber;

    @NotEmpty(message="Account type can not be null or empty.")
    private String accountType;

    @NotEmpty(message="Branch address can not be null or empty.")
    private String branchAddress;

}
