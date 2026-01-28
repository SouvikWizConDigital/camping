package com.wiz.camping.controller;

import com.wiz.camping.dto.*;
import com.wiz.camping.service.InfoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/info")
@RequiredArgsConstructor
public class InfoController {

    private final InfoService infoService;

    @GetMapping("/getinfo")
    public Mono<ResponseEntity<CampingInfo>> getInfo(@RequestParam(defaultValue = "es") String lang) {
        return infoService.getInfo(lang)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @PostMapping("/getbudgets")
    public Mono<ResponseEntity<Budget>> getBudgets(
            @RequestParam(required = true) List<Integer> categoryIds,
            @RequestParam(required = true) String checkin,
            @RequestParam(required = true) String checkout,
            @RequestParam(required = false) List<Integer> facilityIds,
            @RequestParam(required = true) List<Integer> guestAges,
            @RequestParam(defaultValue = "23") String idProperty,
            @RequestParam(defaultValue = "es") String lang,
            @RequestBody(required = true) ProductRequest productList
    ) {
        return infoService.getBudgets(categoryIds, checkin, checkout, facilityIds, guestAges, idProperty, lang, productList)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

}
