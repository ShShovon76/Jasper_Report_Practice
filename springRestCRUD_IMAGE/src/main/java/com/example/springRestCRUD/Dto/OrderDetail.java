package com.example.springRestCRUD.Dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderDetail {
    private Integer orderNumber;
    private Date orderDate;
    private String customerName;
    private String productName;
    private Integer quantityOrdered;
    private BigDecimal priceEach;
    private BigDecimal totalPrice;
}