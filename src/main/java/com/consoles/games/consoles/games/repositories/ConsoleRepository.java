package com.consoles.games.consoles.games.repositories;

import com.consoles.games.consoles.games.entities.Console;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsoleRepository extends JpaRepository<Console, Integer> {
}
