package com.main.project9225.service;

import com.main.project9225.payload.PagedResponse;
import com.main.project9225.payload.tenant.TenantRequest;
import com.main.project9225.payload.tenant.TenantResponse;
import com.main.project9225.payload.tenant.TenantUpdateRequest;


public interface TenantService {
    TenantResponse saveTenant(TenantRequest request);
    TenantResponse updateTenant(TenantUpdateRequest request);
    TenantResponse deleteTenant(String tenantId);
    TenantResponse getTenant(String tenantId);
    TenantResponse getTenantByEmail(String email);
    PagedResponse<TenantResponse> getTenants(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);
}
