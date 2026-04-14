package com.ticketpro.repository;

import com.ticketpro.dto.Evento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface EventoRepository extends JpaRepository<Evento, Long> {
    Optional<Evento> findByNombreIgnoreCase(String nombre);

    // ESTE MÉTODO ES CRUCIAL - Debe existir
    @Query("SELECT DISTINCT e FROM Evento e LEFT JOIN FETCH e.zonas z LEFT JOIN FETCH z.boletas")
    List<Evento> findAllWithDetails();

    List<Evento> findAll();
}
