package com.wiz.camping.controller;

import com.wiz.camping.dto.AvailabilityEmail;
import com.wiz.camping.service.AvailabilityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/email")
@RequiredArgsConstructor
public class AvailabilityController {

    private final AvailabilityService availabilityService;

    @PostMapping("/availability")
    public ResponseEntity<String> notifyAvailability(@RequestBody AvailabilityEmail request) {
        availabilityService.processAvailability(request);
        return ResponseEntity.accepted().body("Email request received and is being processed.");
    }

}
