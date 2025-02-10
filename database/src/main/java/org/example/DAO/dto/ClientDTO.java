package org.example.DAO.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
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

    @NotBlank(message = "Name of client cannot be empty")
    private String clientFirstName;

    @NotBlank(message = "Surname of client cannot be empty")
    private String clientLastName;

    @NotBlank(message = "Mail of client cannot be empty")
    private String clientMail;

    @NotBlank(message = "Password of client cannot be empty")
    @Size(min=4, max=12, message="password must been long between 4 and 12 charsets")
    private String clientPassword;

    @NotEmpty(message = "Address client cannot be empty")
    @NotBlank(message = "Address of client cannot be empty")
    private String clientAddress;

    private int clientPoints;
}
