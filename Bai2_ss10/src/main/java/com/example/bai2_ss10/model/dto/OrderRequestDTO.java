package com.example.bai2_ss10.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderRequestDTO {

    @NotNull
    private Long userId;

    @NotNull
    @Min(value = 1)
    private Double totalAmount;
}
