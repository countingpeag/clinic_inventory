package com.medical.clinic_inventory.CustomExceptions;

public class ProductFoundException extends RuntimeException{
    public ProductFoundException(String message){
        super(message);
    }
}
