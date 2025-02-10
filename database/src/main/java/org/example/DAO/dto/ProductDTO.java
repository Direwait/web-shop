package org.example.DAO.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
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

    @Positive(message = "Category Id must be a positive number")
    private int categoryId;

    @NotBlank(message = "product Name cannot be empty")
    private String productName;

    @Positive(message = "Price cannot be negative")
    private int productPrice;

    @NotBlank(message = "Client Id client cannot be empty")
    private String productImg;
}
