package org.example.DAO.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data

public class ProductOrderCompDTO {
    private int productId;
    private int orderId;
    private int quantity;
}
