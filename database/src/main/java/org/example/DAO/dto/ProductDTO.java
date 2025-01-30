package org.example.DAO.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class ProductDTO {
    private int productId;
    private int categoryId;
    private String productName;
    private int productPrice;
    private String productImg;
}
