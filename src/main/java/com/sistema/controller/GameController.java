package com.sistema.controller;

import com.sistema.model.Game;
import com.sistema.model.Status;
import com.sistema.service.GameService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/games")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService){
        this.gameService = gameService;
    }

    @PostMapping
    public ResponseEntity<Game> adicionarGame(@Valid @RequestBody Game game){ //Metodo Put para salvar o jogo
        Game salvo = gameService.adicionarGame(game);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @GetMapping
    public ResponseEntity<List<Game>> listarTodos(){
        return ResponseEntity.ok(gameService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Game> buscarPorId(@PathVariable Integer id){
        return ResponseEntity.ok(gameService.buscarPorId(id));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Game> atualizarStatus(@PathVariable Integer id, @RequestParam Status status){
        return ResponseEntity.ok(gameService.atualizarStatus(id, status));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removerGame(@PathVariable Integer id){
        gameService.removerGame(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Game>> listarPorStatus(@PathVariable Status status){
        return ResponseEntity.ok(gameService.listarPorStatus(status));
    }

    @GetMapping("/horas")
    public ResponseEntity<List<Game>> listarPorHoras(@RequestParam Double max){
        return ResponseEntity.ok(gameService.listarPorHoras(max));
    }


}
