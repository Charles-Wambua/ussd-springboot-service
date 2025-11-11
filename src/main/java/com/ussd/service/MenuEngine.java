package com.ussd.service;

import com.ussd.entity.UssdSession;
import org.springframework.stereotype.Component;

@Component
public class MenuEngine {

    public UssdResponse next(UssdSession session, String userInput) {
        String menu = session.getMenu();
        if (menu == null) {
            session.setMenu("MAIN_MENU");
            return UssdResponse.continueSession("Welcome\n1. Register\n2. Balance\n3. Transfer");
        }
        switch(menu) {
            case "MAIN_MENU":
                if ("1".equals(userInput)) {
                    session.setMenu("REGISTER_NAME");
                    return UssdResponse.continueSession("Enter your name:");
                } else if ("2".equals(userInput)) {
                    session.setMenu("SHOW_BALANCE");
                    return UssdResponse.continueSession("Please wait...");
                } else if ("3".equals(userInput)) {
                    session.setMenu("TRANSFER_MSISDN");
                    return UssdResponse.continueSession("Enter recipient MSISDN:");
                } else {
                    return UssdResponse.continueSession("Invalid option\n1.Register\n2.Balance\n3.Transfer");
                }
            case "REGISTER_NAME":
                session.getInputs().put("name", userInput);
                session.setMenu("REGISTER_CONFIRM");
                return UssdResponse.continueSession("Confirm registration? 1. Yes 2. No");
            // ... other states ...
        }
        return UssdResponse.endSession("Goodbye");
    }
}
