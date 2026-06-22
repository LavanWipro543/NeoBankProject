package com.neobank.transaction.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StatementDTO {

    private String date;
    private String description;
    private String type;
    private double amount;
    private double balanceAfter;
}
