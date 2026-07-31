package com.xelion.sistema.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.xelion.sistema.model.Marca;

public interface MarcaRepository extends JpaRepository<Marca, Long> {
}
