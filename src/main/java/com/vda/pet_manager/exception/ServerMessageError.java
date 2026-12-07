package com.vda.pet_manager.exception;
import java.time.LocalTime;

public class ServerMessageError {

    private final String message;
    private final String detailedMessage;
    private final LocalTime errorTime;

    public ServerMessageError(String message, String detailedMessage){
        this.message = message;
        this.detailedMessage = detailedMessage;
        this.errorTime = LocalTime.now();
    }

    public String getMessage() {
        return message;
    }

    public String getDetailedMessage() {
        return detailedMessage;
    }

    public LocalTime getErrorTime() {
        return errorTime;
    }
}
