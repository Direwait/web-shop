package org.example.model;

import jakarta.persistence.*;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.example.role.Role;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;


import java.io.Serializable;
import java.util.Collection;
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
public class Client implements Serializable, UserDetails {
    @Id
    @Column(name = "client_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int clientId;

    @Column(name = "client_first_name")
    private String clientFirstName;

    @Column(name = "client_last_name")
    private String clientLastName;

    @Column(name = "client_mail")
    @NotEmpty(message = "Mail of client cannot be empty")
    @NotBlank(message = "Mail of client cannot be empty")
    private String clientMail;

    @Column(name = "client_password")
    @NotEmpty(message = "Password of client cannot be empty")
    @NotBlank(message = "Name of client cannot be empty")
    private String clientPassword;

    @Column(name = "client_address")
    private String clientAddress;

    @Column(name = "client_points")
    private int clientPoints;

    @Enumerated(EnumType.STRING)
    private Role role;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(role.name()));
    }

    @Override
    public String getPassword() {
        return clientPassword;
    }

    @Override
    public String getUsername() {
        return clientMail;
    }

}
