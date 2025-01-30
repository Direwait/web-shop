package org.example.DAO.dto;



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
    private int orderId;
    private Date transactionDate;
    private int transactionAmount;
    private int transactionPoints;

}
