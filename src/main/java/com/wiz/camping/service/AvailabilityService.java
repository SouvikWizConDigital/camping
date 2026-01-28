package com.wiz.camping.service;

import com.wiz.camping.dto.AvailabilityEmail;

public interface AvailabilityService {

    void processAvailability(AvailabilityEmail availabilityEmail);

}
