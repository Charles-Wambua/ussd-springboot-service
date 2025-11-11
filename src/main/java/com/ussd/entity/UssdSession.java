package com.ussd.entity;

import jakarta.persistence.*;
import java.util.HashMap;
import java.util.Map;

@Entity
@Table(name = "ussd_sessions")
public class UssdSession {

    @Id
    private String sessionId;

    private String phoneNumber;
    private String menu;

    @ElementCollection
    @CollectionTable(name = "ussd_session_inputs", joinColumns = @JoinColumn(name = "session_id"))
    @MapKeyColumn(name = "input_key")
    @Column(name = "input_value")
    private Map<String, String> inputs = new HashMap<>();

    public UssdSession() {}

    public UssdSession(String sessionId, String phoneNumber) {
        this.sessionId = sessionId;
        this.phoneNumber = phoneNumber;
    }

    // getters & setters
    public String getSessionId() { return sessionId; }
    public void setSessionId(String sessionId) { this.sessionId = sessionId; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public String getMenu() { return menu; }
    public void setMenu(String menu) { this.menu = menu; }
    public Map<String, String> getInputs() { return inputs; }
    public void setInputs(Map<String, String> inputs) { this.inputs = inputs; }
}
