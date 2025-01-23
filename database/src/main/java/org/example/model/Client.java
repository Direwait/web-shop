package org.example.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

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
    @NotEmpty(message = "Name of client cannot be empty")
    private String clientFirstName;

    @Column(name = "client_last_name")
    @NotEmpty(message = "Surname of client cannot be empty")
    private String clientLastName;

    @NotEmpty(message = "Mail of client cannot be empty")
    @Column(name = "client_mail")
    private String clientMail;

    @NotEmpty(message = "Password of client cannot be empty")
    @Column(name = "client_password")
    private String clientPassword;

    @NotEmpty(message = "Address client cannot be empty")
    @Column(name = "client_address")
    private String clientAddress;

    @Column(name = "client_points")
    @NotEmpty(message = "clientPoints cannot be empty")
    private int clientPoints;
}
