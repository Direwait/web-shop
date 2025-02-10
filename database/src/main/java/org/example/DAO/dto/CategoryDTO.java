package org.example.DAO.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
@Setter
@Getter
public class CategoryDTO {
    private int categoryId;

    @NotBlank(message = "Name of category cannot be empty")
    private String name;
}