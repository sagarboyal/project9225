package com.main.project9225.payload.tenant;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TenantRequest {
    private String id;
    private String organization;
    private String name;
    private String email;
    private String password;
    private String role;
}
