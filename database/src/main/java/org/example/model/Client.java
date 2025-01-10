package org.example.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import java.io.Serializable;
import java.util.List;

@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Table
@Entity

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class Client implements Serializable {
    @Id
    @Column(name = "client_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int clientId;
    @Column(name = "client_first_name")
    private String clientFirstName;
    @Column(name = "client_last_name")
    private String clientLastName;
    @Column(name = "client_mail")
    private String clientMail;
    @Column(name = "client_password")
    private String clientPassword;
    @Column(name = "client_address")
    private String clientAddress;
    @Column(name = "client_points")
    private int clientPoints;
}
