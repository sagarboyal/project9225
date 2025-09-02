package com.main.project9225.config.authService;

import com.main.project9225.document.Tenant;
import com.main.project9225.exceptionConfig.exceptions.APIException;
import com.main.project9225.repository.TenantRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class TenantDetailsService implements UserDetailsService {

    private final TenantRepository tenantRepository;

    public TenantDetailsService(TenantRepository tenantRepository) {
        this.tenantRepository = tenantRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Tenant tenant = tenantRepository.findByEmail(email)
                .orElseThrow(() -> new APIException("Tenant with email [" + email + "] not found"));
        return TenantDetails.build(tenant);
    }
}

