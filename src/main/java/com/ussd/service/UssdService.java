package com.ussd.service;

import com.ussd.dto.UssdRequest;
import com.ussd.entity.UssdSession;
import com.ussd.repository.UssdSessionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UssdService {

    private final UssdSessionRepository sessionRepository;
    private final MenuEngine menuEngine;

    public UssdService(UssdSessionRepository sessionRepository, MenuEngine menuEngine) {
        this.sessionRepository = sessionRepository;
        this.menuEngine = menuEngine;
    }

    @Transactional
    public String handleRequest(UssdRequest request) {
        String sessionId = request.getSessionId();
        String phone = request.getPhoneNumber();
        String userInput = request.getText() != null ? request.getText().trim() : "";

        // Fetch or create session
        UssdSession session = sessionRepository.findById(sessionId)
                .orElse(new UssdSession(sessionId, phone));

        // Pass session and user input to menu engine
        UssdResponse response = menuEngine.next(session, userInput);

        // Persist session changes
        sessionRepository.save(session);

        // Return response as plain text for USSD gateway
        return response.toText();
    }
}
