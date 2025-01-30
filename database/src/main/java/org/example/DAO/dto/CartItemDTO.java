package org.example.DAO.dto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
@Setter
@Getter
public class CartItemDTO {
    private int cartItemId;
    private int cartId;
    private int productId;
    private int cartItemQuantity;
}
