package org.example.DAO.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
@Setter
@Getter
public class CartItemDTO {
    private int cartItemId;

    @NotBlank(message = "Cart ID cannot be empty")
    @Positive(message = "Cart ID must be a positive number")
    private int cartId;

    @NotBlank(message = "Product ID cannot be empty")
    @Positive(message = "Product ID must be a positive number")
    private int productId;

    @NotBlank(message = "cartItemQuantity cannot be empty")
    @Positive(message = "cartItemQuantity must be a positive number")
    private int cartItemQuantity;
}
