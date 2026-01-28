package com.wiz.camping.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CategoryGroup {

    private Integer categoryGroupId;
    private String categoryGroupName;
    private List<Category> categoryList;

}
