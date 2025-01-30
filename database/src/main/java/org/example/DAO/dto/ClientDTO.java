package org.example.DAO.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class ClientDTO {
    private int clientId;

    private String clientFirstName;

    private String clientLastName;

    private String clientMail;
    private String clientPassword;
    private String clientAddress;

    private int clientPoints;
}
