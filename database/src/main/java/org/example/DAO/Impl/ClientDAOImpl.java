
package org.example.DAO.Impl;


import org.example.model.Client;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.FluentQuery;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.function.Function;


@Repository
public interface ClientDAOImpl extends JpaRepository<Client, Integer> {


    Optional<Client> findByClientMail(String mail) throws UsernameNotFoundException;

}
