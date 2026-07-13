package com.commercesaas.entity;

public class AuthenticatedUser {
    private String email;
    private Long businessId;
    private String role;

    public AuthenticatedUser(String email,
                             Long businessId,
                             String role) {
        this.email = email;
        this.businessId = businessId;
        this.role = role;
    }

    public String getEmail() {
        return email;
    }

    public Long getBusinessId() {
        return businessId;
    }

    public String getRole() {
        return role;
    }
}
