package com.ussd.controller;

import com.ussd.dto.UssdRequest;
import com.ussd.service.UssdService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ussd")
@Tag(name = "USSD", description = "USSD Gateway API")
public class UssdController {

    private final UssdService ussdService;

    public UssdController(UssdService ussdService) {
        this.ussdService = ussdService;
    }

    @PostMapping("/gateway")
    @Operation(
            summary = "Handle USSD requests",
            description = "Receives USSD requests from a gateway and returns the appropriate USSD menu response."
    )
    public ResponseEntity<String> gateway(@RequestBody UssdRequest req) {
        String response = ussdService.handleRequest(req);
        return ResponseEntity.ok(response);
    }
}
