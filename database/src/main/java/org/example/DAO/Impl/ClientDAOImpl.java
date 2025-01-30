
package org.example.DAO.Impl;


import org.example.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface ClientDAOImpl extends JpaRepository<Client, Integer> {

}
