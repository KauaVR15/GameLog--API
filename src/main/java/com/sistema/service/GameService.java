package com.sistema.service;

import com.sistema.model.Game;
import com.sistema.model.Status;
import com.sistema.repository.GameRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GameService {

    private final GameRepository gameRepository;

    public GameService(GameRepository gameRepository){
        this.gameRepository = gameRepository;
    }

    public Game adicionarGame(Game game){
        if(game.getStatus() == null){
            game.setStatus(Status.Backlog);
        }

        return gameRepository.save(game);
    }

    public List<Game> listarTodos(){
        return gameRepository.findAll();
    }

    public Game buscarPorId(Integer id){
        return gameRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Jogo não encontrado com o id: " + id));
    }

    public Game atualizarStatus(Integer id, Status novoStatus){
        Game game = buscarPorId(id);
        game.setStatus(novoStatus);
        return gameRepository.save(game);
    }

    public void removerGame(Integer id){
        if(!gameRepository.existsById(id)){
            throw new IllegalArgumentException("Jogo não encontrado com o id: " + id);
        }
        gameRepository.deleteById(id);
    }

    public List<Game> listarPorStatus(Status status){ //Lista do tipo Game, pq vai retornar varios
        return gameRepository.findByStatus(status);
    }

    public List<Game> listarPorHoras(Double horas){
        return gameRepository.findByHorasCampanhaLessThanEqual(horas);
    }

}
