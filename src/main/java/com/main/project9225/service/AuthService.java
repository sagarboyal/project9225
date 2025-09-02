package com.main.project9225.service;

import com.main.project9225.payload.MessageResponse;
import com.main.project9225.payload.auth.SignInRequest;
import com.main.project9225.payload.auth.SignInResponse;
import com.main.project9225.payload.tenant.TenantRequest;
import com.main.project9225.payload.tenant.TenantResponse;

public interface AuthService {
    SignInResponse signIn(SignInRequest signInRequest);
    MessageResponse signUp(TenantRequest tenantRequest);
    TenantResponse getLoggedInTenant();
}
