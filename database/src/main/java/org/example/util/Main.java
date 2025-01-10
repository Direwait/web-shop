package org.example.util;


import com.hazelcast.core.Hazelcast;
import com.hazelcast.core.HazelcastInstance;
import org.example.DAO.Impl.*;
import java.sql.SQLException;


public class Main {
    public static void main(String[] args) throws SQLException {
        HazelcastConfig.start();
        ClientDAOImpl a=new ClientDAOImpl();
        System.out.println(a.getAll());
    }
}
