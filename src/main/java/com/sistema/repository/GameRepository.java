package com.sistema.repository;

import com.sistema.model.Game;
import com.sistema.model.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GameRepository extends JpaRepository<Game, Integer> {

    List<Game> findByStatus(Status status);
    List<Game> findByHorasCampanhaLessThanEqual(Double horas);

}
