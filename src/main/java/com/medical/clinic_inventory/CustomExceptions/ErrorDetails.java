package com.medical.clinic_inventory.CustomExceptions;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ErrorDetails {
    private LocalDateTime timeStamp;
    private String message;
    private String details;

    public ErrorDetails(LocalDateTime timeStamp, String message, String details) {
        this.timeStamp = timeStamp;
        this.message = message;
        this.details = details;
    }
}
