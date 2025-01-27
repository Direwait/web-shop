package org.example.model;

import jakarta.persistence.*;

import lombok.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.validator.constraints.NotEmpty;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.util.List;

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
    @NotBlank(message = "Name of client cannot be empty")
    private String clientLastName;

    @NotEmpty(message = "Mail of client cannot be empty")
    @Column(name = "client_mail")
    @NotBlank(message = "Name of client cannot be empty")
    private String clientMail;

    @NotEmpty(message = "Password of client cannot be empty")
    @Column(name = "client_password")
    @NotBlank(message = "Name of client cannot be empty")
    @Size(min=4, max=12, message="password must been long between 4 and 12 charsets")
    private String clientPassword;

    @NotEmpty(message = "Address client cannot be empty")
    @Column(name = "client_address")
    @NotBlank(message = "Name of client cannot be empty")
    private String clientAddress;

    @Column(name = "client_points")
    private int clientPoints;

}
