package com.main.project9225.serviceimpl;

import com.main.project9225.document.Role;
import com.main.project9225.document.Tenant;
import com.main.project9225.exceptionConfig.exceptions.APIException;
import com.main.project9225.payload.PagedResponse;
import com.main.project9225.payload.tenant.TenantRequest;
import com.main.project9225.payload.tenant.TenantResponse;
import com.main.project9225.payload.tenant.TenantUpdateRequest;
import com.main.project9225.repository.TenantRepository;
import com.main.project9225.service.TenantService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TenantServiceImpl implements TenantService {

    private final TenantRepository tenantRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public TenantResponse saveTenant(TenantRequest request) {
       if(tenantRepository.findByEmail(request.getEmail()).isPresent()){
           throw  new APIException("organisation with this email already exists");
       }
        Tenant data = convertToDocument(request);
        data.setRole(Role.ROLE_ADMIN);
        data.setCreatedAt(Instant.now());
        data.setUpdatedAt(Instant.now());
        data.setPassword(passwordEncoder.encode(data.getPassword()));

        data = tenantRepository.save(data);
        return convertToResponse(data);
    }


    @Override
    public TenantResponse updateTenant(TenantUpdateRequest request) {
        Tenant data = getTenetById(request.getId());

        if (request.getOrganization() != null && !request.getOrganization().trim().isEmpty()) {
            data.setOrganization(request.getOrganization().trim());
        }

        if (request.getName() != null && !request.getName().trim().isEmpty()) {
            data.setName(request.getName().trim());
        }

        if (request.getEmail() != null && !request.getEmail().trim().isEmpty()
                && !request.getEmail().equals(data.getEmail())) {

            boolean emailExists = tenantRepository.findByEmail(request.getEmail().trim()).isPresent();
            if (emailExists) {
                throw new APIException("Email already exists: " + request.getEmail());
            }

            data.setEmail(request.getEmail().trim());
        }

        if (request.getPassword() != null && !request.getPassword().trim().isEmpty()) {
            data.setPassword(passwordEncoder.encode(request.getPassword()));
        }
        data.setUpdatedAt(Instant.now());

        Tenant updatedTenant = tenantRepository.save(data);
        return convertToResponse(updatedTenant);
    }


    @Override
    public TenantResponse deleteTenant(String tenantId) {
        Tenant data = getTenetById(tenantId);
        tenantRepository.delete(data);
        return convertToResponse(data);
    }

    @Override
    public TenantResponse getTenant(String tenantId) {
        return convertToResponse(getTenetById(tenantId));
    }

    @Override
    public TenantResponse getTenantByEmail(String email) {
        return convertToResponse(tenantRepository.findByEmail(email)
        .orElseThrow(() -> new APIException("Email not found")));
    }

    @Override
    public PagedResponse<TenantResponse> getTenants(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder) {
        Sort sort = sortOrder.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageDetails = PageRequest.of(pageNumber, pageSize, sort);
        Page<Tenant> tenantPage = tenantRepository.findAll(pageDetails);
        return getPagedResponse(tenantPage);
    }

    private Tenant convertToDocument(TenantRequest tenantRequest) {
        return new Tenant(
                tenantRequest.getId(),
                tenantRequest.getOrganization(),
                tenantRequest.getEmail(),
                tenantRequest.getName(),
                tenantRequest.getPassword(),
                tenantRequest.getRole() == null ? null : convertToRole(tenantRequest.getRole())
                );
    }

    private Role convertToRole(String role) {
        return Role.valueOf(role.toUpperCase());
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

    private PagedResponse<TenantResponse> getPagedResponse(Page<Tenant> tenantPage) {
        List<Tenant> tenants = tenantPage.getContent();

        if (tenants.isEmpty())
            throw new APIException("No Tenant found!");

        List<TenantResponse> productDTOS = tenants.stream()
                .map(this::convertToResponse)
                .toList();

        return PagedResponse.<TenantResponse>builder()
                .content(productDTOS)
                .pageNumber(tenantPage.getNumber())
                .pageSize(tenantPage.getSize())
                .totalElements(tenantPage.getTotalElements())
                .totalPages(tenantPage.getTotalPages())
                .lastPage(tenantPage.isLast())
                .build();
    }

    private Tenant getTenetById(String tenantId) {
        return tenantRepository.findById(tenantId)
                .orElseThrow(() ->
                        new APIException("tenant with this id : "+ tenantId + " not found!"));
    }
}
