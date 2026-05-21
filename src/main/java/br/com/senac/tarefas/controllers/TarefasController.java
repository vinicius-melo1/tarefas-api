package br.com.senac.tarefas.controllers;

import br.com.senac.tarefas.dtos.TarefasFiltroDto;
import br.com.senac.tarefas.dtos.TarefasRequestDto;
import br.com.senac.tarefas.entidades.Tarefas;
import br.com.senac.tarefas.services.TarefasService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/tarefas")
public class TarefasController {
    private TarefasService tarefasService;

    public TarefasController(TarefasService tarefasService) {
        this.tarefasService = tarefasService;
    }

    @GetMapping("/listar")
    public ResponseEntity<List<Tarefas>> listar(TarefasFiltroDto filtro) {
        return ResponseEntity
                .ok(tarefasService.listar(filtro));
    }
    

    @PostMapping("/criar")
    public ResponseEntity<Tarefas> criar(@RequestBody TarefasRequestDto cliente) {
        try {
            return ResponseEntity.ok(tarefasService.criar(cliente));
        } catch(Exception e) {
            return ResponseEntity.badRequest().body(null);
        }
    }

    @PutMapping("/atualizar/{id}")
    public ResponseEntity<Tarefas> atualizar(
            @RequestBody TarefasRequestDto cliente,
            @PathVariable Long id) {

        try {
            return ResponseEntity.ok(tarefasService.atualizar(id,cliente));
        } catch (RuntimeException e){
            return ResponseEntity.badRequest().body(null);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(null);
        }

    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<Void> deletar(
            @PathVariable Long id) {
        try{
            tarefasService.deletar(id);
            return ResponseEntity.ok(null);
        } catch (RuntimeException e){
            return ResponseEntity.badRequest().body(null);
        } catch(Exception e) {
            return ResponseEntity.internalServerError().body(null);
        }
    }
}
