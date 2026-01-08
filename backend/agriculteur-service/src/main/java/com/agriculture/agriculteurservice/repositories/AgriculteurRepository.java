package com.agriculture.agriculteurservice.repositories;

import com.agriculture.agriculteurservice.entities.Agriculteur;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

@Repository
public interface AgriculteurRepository extends JpaRepository<Agriculteur, Long> {
    @Query("SELECT DISTINCT a FROM Agriculteur a LEFT JOIN FETCH a.exploitations")
    List<Agriculteur> findAllWithExploitations();
    
 
}