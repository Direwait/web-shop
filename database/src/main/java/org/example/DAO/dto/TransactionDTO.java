package org.example.DAO.dto;



import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class TransactionDTO {
    private int transactionId;

    @NotBlank(message = "orderId cannot be empty")
    private int orderId;

    @NotBlank(message = "transactionDate cannot be empty")
    private Date transactionDate;

    @NotBlank(message = "transactionAmount cannot be empty")
    private int transactionAmount;

    @NotBlank(message = "transactionPoints cannot be empty")
    private int transactionPoints;

}
