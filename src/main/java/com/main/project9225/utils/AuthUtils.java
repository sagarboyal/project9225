package com.main.project9225.utils;

import com.main.project9225.document.Tenant;
import com.main.project9225.repository.TenantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuthUtils {
    private final TenantRepository  tenantRepository;

    public String loggedInEmail() {
        return loggedInUser().getEmail();
    }

    public Tenant loggedInUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return tenantRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new UsernameNotFoundException("User is not logged in. Please log in to continue."));
    }
}
