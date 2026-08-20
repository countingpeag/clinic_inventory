package com.medical.clinic_inventory.models;

import lombok.Data;

@Data
public class AuthRequest {
    private String username;
    private String password;
}
