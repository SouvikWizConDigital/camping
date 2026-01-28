package com.wiz.camping.service.Impl;

import com.wiz.camping.dto.AvailabilityEmail;
import com.wiz.camping.service.AvailabilityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AvailabilityServiceImpl implements AvailabilityService {

    private final SendEmailServiceImpl sendEmailService;

    @Override
    public void processAvailability(AvailabilityEmail availabilityEmail) {

        sendEmailService.sendAvailabilityEmail(availabilityEmail.getName(), availabilityEmail.getEmail(), availabilityEmail.getAvailability());

    }

}
