package com.NutriVida.bd.repository;

import com.NutriVida.bd.model.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository 
public interface ServicioRepository extends JpaRepository<Servicio, Long> {
}
