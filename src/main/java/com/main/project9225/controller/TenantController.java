package com.main.project9225.controller;

import com.main.project9225.constraint.AppConstraints;
import com.main.project9225.payload.PagedResponse;
import com.main.project9225.payload.tenant.TenantRequest;
import com.main.project9225.payload.tenant.TenantResponse;
import com.main.project9225.payload.tenant.TenantUpdateRequest;
import com.main.project9225.service.TenantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tenant")
@RequiredArgsConstructor
public class TenantController {

    private final TenantService tenantService;

    @GetMapping
    public ResponseEntity<PagedResponse<TenantResponse>> getTenantHandler(
            @RequestParam(name = "pageNumber", defaultValue = AppConstraints.PAGE_NUMBER, required = false) Integer pageNumber,
            @RequestParam(name = "pageSize", defaultValue = AppConstraints.PAGE_SIZE, required = false) Integer pageSize,
            @RequestParam(name = "sortBy", defaultValue = AppConstraints.DEFAULT_SORT_BY, required = false) String sortBy,
            @RequestParam(name = "sortOrder", defaultValue = AppConstraints.SORT_DIR, required = false) String sortOrder
    ) {
        return ResponseEntity.ok(tenantService.getTenants(pageNumber, pageSize, sortBy, sortOrder));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TenantResponse> getTenantById(@PathVariable String id) {
        return ResponseEntity.ok(tenantService.getTenant(id));
    }

    @PostMapping
    public ResponseEntity<TenantResponse> tenantCreationRequestHandler(@Valid @RequestBody TenantRequest tenantRequest){
        return ResponseEntity.ok(tenantService.saveTenant(tenantRequest));
    }

    @PutMapping
    public ResponseEntity<TenantResponse> tenantUpdateRequestHandler(@Valid @RequestBody TenantUpdateRequest tenantRequest){
        return ResponseEntity.ok(tenantService.updateTenant(tenantRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<TenantResponse> tenantDeleteRequestHandler(@PathVariable String id){
        return ResponseEntity.ok(tenantService.deleteTenant(id));
    }
}
