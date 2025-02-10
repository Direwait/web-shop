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
public class OrderDTO {
    private int orderId;

    @Positive(message = "Client Id must be a positive number")
    private int clientId;
}
