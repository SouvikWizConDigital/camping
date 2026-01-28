package com.wiz.camping.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CampingInfo {

    private List<Language> languageList;
    private List<CategoryGroup> categoryGroupList;
    private List<Facility> facilityList;
    private List<Product> productList;

}
