package org.example.DAO.dto;

import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data

public class ProductOrderCompDTO {

    @Positive(message = "productId cannot be empty")
    private int productId;

    @Positive(message = "orderId cannot be empty")
    private int orderId;

    @Positive(message = "quantity cannot be empty")
    private int quantity;
}
