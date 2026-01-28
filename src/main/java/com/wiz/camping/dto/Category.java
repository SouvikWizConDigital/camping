package com.wiz.camping.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Category {

    private Integer categoryId;
    private Integer categoryGroupId;
    private String categoryName;
    private String categoryGroupName;

}
