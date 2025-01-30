package org.example.DAO.dto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
@Setter
@Getter
public class CategoryDTO {

    private int categoryId;
    private String name;
}