package com.ussd.service;

public class UssdResponse {

    private final String type; // "CON" or "END"
    private final String message;

    public UssdResponse(String type, String message) {
        this.type = type;
        this.message = message;
    }

    public static UssdResponse continueSession(String message) {
        return new UssdResponse("CON", message);
    }

    public static UssdResponse endSession(String message) {
        return new UssdResponse("END", message);
    }

    public String toText() {
        return type + " " + message;
    }

    public String getType() {
        return type;
    }

    public String getMessage() {
        return message;
    }
}
