package com.wiz.camping.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.wiz.camping.dto.*;
import org.springframework.web.bind.annotation.RequestParam;
import reactor.core.publisher.Mono;

import java.util.List;

public interface InfoService {

    Mono<CampingInfo> getInfo(String lang);

    Mono<Budget> getBudgets(
            List<Integer> categoryIds,
            String checkin,
            String checkout,
            List<Integer> facilityIds,
            List<Integer> guestAges,
            String idProperty,
            String lang,
            ProductRequest productList
    );

}
