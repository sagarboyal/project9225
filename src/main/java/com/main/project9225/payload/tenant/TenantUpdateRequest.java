package com.main.project9225.payload.tenant;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TenantUpdateRequest {

    @NotBlank(message = "Tenant ID is required")
    private String id;
    private String organization;
    private String name;

    @Email(message = "Invalid email format")
    private String email;
    private String password;
}
