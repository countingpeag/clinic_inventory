package com.medical.clinic_inventory.models;

import lombok.AccessLevel;
import lombok.Data;
import lombok.Setter;

@Data
public class Product {
    @Setter(AccessLevel.NONE)
    private int id;
    private int quantity;
    private String name;
    private String description;
}
