package org.example.model;

import jakarta.persistence.*;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;


import java.io.Serializable;


@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_ONLY)
@Table
@Entity

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
@Setter
@Getter
public class Client implements Serializable {
    @Id
    @Column(name = "client_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int clientId;

    @Column(name = "client_first_name")
    @NotBlank(message = "Name of client cannot be empty")
    private String clientFirstName;

    @Column(name = "client_last_name")
    @NotBlank(message = "Surname of client cannot be empty")
    private String clientLastName;

    @Column(name = "client_mail")
    @NotEmpty(message = "Mail of client cannot be empty")
    @NotBlank(message = "Mail of client cannot be empty")
    private String clientMail;

    @Column(name = "client_password")
    @NotEmpty(message = "Password of client cannot be empty")
    @NotBlank(message = "Name of client cannot be empty")
    @Size(min=4, max=12, message="password must been long between 4 and 12 charsets")
    private String clientPassword;

    @Column(name = "client_address")
    @NotEmpty(message = "Address client cannot be empty")
    @NotBlank(message = "Address of client cannot be empty")
    private String clientAddress;

    @Column(name = "client_points")
    private int clientPoints;

}
