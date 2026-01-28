package com.wiz.camping.service.Impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.wiz.camping.dto.*;
import com.wiz.camping.service.InfoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InfoServiceImpl implements InfoService {

    private final WebClient webClient;

    @Override
    public Mono<CampingInfo> getInfo(String lang) {
        return webClient.get()
                .uri(u -> u.path("/api/info")
                        .queryParam("idProperty", "23")
                        .queryParam("lang", lang)
                        .queryParam("mode", "v4")
                        .build())
                .retrieve()
                .bodyToMono(JsonNode.class)
                .timeout(Duration.ofSeconds(20))
                .map(this::mapJsonToCampingInfo)
                .onErrorResume(e -> {
                    System.err.println("API Call Failed: " + e.getMessage());
                    return Mono.just(new CampingInfo());
                });
    }

    private CampingInfo mapJsonToCampingInfo(JsonNode json) {
        // 1. Map Languages
        List<Language> languageList = new ArrayList<>();
        json.path("langs").forEach(node -> {
            String iso = node.path("ISO").asText();
            languageList.add(new Language(translateIsoToEnglish(iso), iso));
        });

        // 2. Map Category Group Names
        Map<Integer, String> groupNames = new HashMap<>();
        json.path("categoryGroups").forEach(node ->
                groupNames.put(node.path("idCategoryGroup").asInt(), node.path("name").asText()));

        // 3. Map Categories and group them by Group ID
        Map<Integer, List<Category>> categoriesByGroup = new HashMap<>();
        json.path("categories").forEach(node -> {
            int catId = node.path("idCategory").asInt();
            int groupId = node.path("idCategoryGroup").asInt();
            String groupName = groupNames.getOrDefault(groupId, "Unknown Group");

            Category cat = new Category(
                    catId,
                    groupId,
                    node.path("name").asText(),
                    groupName
            );
            categoriesByGroup.computeIfAbsent(groupId, k -> new ArrayList<>()).add(cat);
        });

        // 4. Create CategoryGroupList
        List<CategoryGroup> categoryGroupList = new ArrayList<>();
        groupNames.forEach((id, name) -> {
            categoryGroupList.add(new CategoryGroup(id, name, categoriesByGroup.getOrDefault(id, new ArrayList<>())));
        });

        // 5. Map FacilityList
        List<Facility> facilityList = new ArrayList<>();
        json.path("facilities").forEach(node -> {
            facilityList.add(new Facility(
                    node.path("idFacility").asInt(),
                    node.path("name").asText()
            ));
        });

        // 6. Map ProductList
        List<Product> productList = new ArrayList<>();
        JsonNode productsNode = json.path("products");
        if (productsNode.isArray()) {
            for (JsonNode pNode : productsNode) {
                productList.add(new Product(
                        pNode.path("idProduct").asInt(),
                        pNode.path("name").asText()
                ));
            }
        }

        return new CampingInfo(languageList, categoryGroupList, facilityList, productList);
    }

    private String translateIsoToEnglish(String iso) {
        return switch (iso.toLowerCase()) {
            case "ca" -> "Catalan";
            case "de" -> "German";
            case "es" -> "Spanish";
            case "fr" -> "French";
            case "en" -> "English";
            case "it" -> "Italian";
            case "nl" -> "Dutch";
            default -> iso;
        };
    }

    @Override
    public Mono<Budget> getBudgets(List<Integer> categoryIds, String checkin, String checkout,
                                   List<Integer> facilityIds, List<Integer> guestAges,
                                   String idProperty, String lang, ProductRequest productRequest) {

        if (categoryIds == null || categoryIds.isEmpty() || checkin == null || checkout == null ||
                productRequest == null || productRequest.getProductList() == null || productRequest.getProductList().isEmpty()) {
            return Mono.error(new IllegalArgumentException("Mandatory parameters missing."));
        }

        Map<Integer, String> nameMap = productRequest.getProductList().stream()
                .filter(p -> p.getProductId() != null)
                .collect(Collectors.toMap(
                        Product::getProductId,
                        p -> p.getProductName() == null ? "" : p.getProductName(),
                        (existing, replacement) -> existing
                ));

        String categoryString = String.join(",", categoryIds.stream().map(Object::toString).toList());
        String facilityString = (facilityIds == null) ? "" : String.join(",", facilityIds.stream().map(Object::toString).toList());
        String ageString = String.join(",", guestAges.stream().map(Object::toString).toList());

        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/budgets")
                        .queryParam("categoryIds", categoryString)
                        .queryParam("checkin", checkin)
                        .queryParam("checkout", checkout)
                        .queryParam("facilityIds", facilityString)
                        .queryParam("guestAges", ageString)
                        .queryParam("idProperty", idProperty)
                        .queryParam("lang", lang)
                        .build())
                .retrieve()
                .bodyToMono(JsonNode.class)
                .timeout(Duration.ofSeconds(20))
                .map(jsonNode -> {
                    List<BudgetResponse> responseList = new ArrayList<>();
                    JsonNode budgets = jsonNode.path("budgets");

                    if (budgets.isArray()) {
                        budgets.forEach(b -> {
                            int prodId = b.path("idProduct").asInt();

                            responseList.add(new BudgetResponse(
                                    b.path("idProperty").asInt(),
                                    prodId,
                                    // Use the map we created in Step 2
                                    nameMap.getOrDefault(prodId, "Unknown Product"),
                                    formatDateWithDay(b.path("checkin").asText()),
                                    formatDateWithDay(b.path("checkout").asText()),
                                    b.path("totalPrice").asDouble(),
                                    b.path("touristTax").asDouble(),
                                    b.path("discount").asDouble()
                            ));
                        });
                    }
                    return new Budget(responseList);
                })
                .onErrorResume(e -> {
                    System.err.println("API Call Failed: " + e.getMessage());
                    return Mono.just(new Budget(new ArrayList<>()));
                });
    }

    private String formatDateWithDay(String isoDate) {
        if (isoDate == null || isoDate.length() < 10)
            return isoDate;
        try {
            String datePart = isoDate.substring(0, 10);
            LocalDate date = LocalDate.parse(datePart);
            String dayName = date.getDayOfWeek().name();
            dayName = dayName.charAt(0) + dayName.substring(1).toLowerCase();
            return dayName + " " + datePart;
        } catch (Exception e) {
            return isoDate;
        }
    }


}
