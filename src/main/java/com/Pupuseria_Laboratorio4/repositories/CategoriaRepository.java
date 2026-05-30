package com.Pupuseria_Laboratorio4.repositories;

import com.Pupuseria_Laboratorio4.models.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}