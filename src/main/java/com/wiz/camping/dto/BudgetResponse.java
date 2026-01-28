package com.wiz.camping.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class BudgetResponse {

    private Integer propertyId;
    private Integer productId;
    private String productName;
    private String checkinDate;
    private String checkoutDate;
    private Double totalPrice;
    private Double touristTax;
    private Double discount;

}
