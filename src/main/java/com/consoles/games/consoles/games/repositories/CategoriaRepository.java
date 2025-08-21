package com.consoles.games.consoles.games.repositories;

import com.consoles.games.consoles.games.entities.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {
}
