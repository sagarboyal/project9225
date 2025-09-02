package com.main.project9225.serviceimpl;

import com.main.project9225.config.jwt.JwtUtils;
import com.main.project9225.document.Tenant;
import com.main.project9225.payload.MessageResponse;
import com.main.project9225.payload.auth.SignInRequest;
import com.main.project9225.payload.auth.SignInResponse;
import com.main.project9225.payload.tenant.TenantRequest;
import com.main.project9225.payload.tenant.TenantResponse;
import com.main.project9225.service.AuthService;
import com.main.project9225.service.TenantService;
import com.main.project9225.utils.AuthUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final JwtUtils jwtUtils;
    private final AuthenticationManager authenticationManager;
    private final TenantService tenantService;
    private final AuthUtils authUtils;

    @Override
    public SignInResponse signIn(SignInRequest signInRequest) {
        Authentication authentication;
        authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        signInRequest.getEmail(),
                        signInRequest.getPassword()
                )
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        String jwtToken = jwtUtils.generateTokenFromUsername(userDetails);

        return SignInResponse.builder()
                .username(userDetails.getUsername())
                .token(jwtToken)
                .build();
    }

    @Override
    public MessageResponse signUp(TenantRequest tenantRequest) {
        TenantResponse tenantResponse = tenantService.saveTenant(tenantRequest);
        return new MessageResponse("Organisation Registration Successful! with mail: " + tenantResponse.getEmail());
    }

    @Override
    public TenantResponse getLoggedInTenant() {
        Tenant tenant = authUtils.loggedInUser();
        return convertToResponse(tenant);
    }

    private TenantResponse convertToResponse(Tenant  tenant) {
        return TenantResponse.builder()
                .id(tenant.getId())
                .organization(tenant.getOrganization())
                .name(tenant.getName())
                .email(tenant.getEmail())
                .role(tenant.getRole().toString())
                .build();
    }

}
