package com.consoles.games.consoles.games.controllers;

import com.consoles.games.consoles.games.entities.Categoria;
import com.consoles.games.consoles.games.repositories.CategoriaRepository;
import com.consoles.games.consoles.games.services.CategoriaService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;
    private final CategoriaRepository categoriaRepository;

    public CategoriaController(CategoriaService categoriaService, CategoriaRepository categoriaRepository) {
        this.categoriaService = categoriaService;
        this.categoriaRepository = categoriaRepository;
    }

    //Enviar dados POST
    @PostMapping
    public ResponseEntity<Categoria> addCategoria(@RequestBody Categoria categoria){
        Categoria savedCategoria = categoriaService.addCategoria(categoria);
        URI location = URI.create("/categorias/" + savedCategoria.getId());
        return ResponseEntity.created(location).body(savedCategoria);
    }
    //get por id MAP
    @GetMapping("{/id}")
    public ResponseEntity<Categoria> findById(@PathVariable(name = "id") Integer id){
        return ResponseEntity.ok(categoriaService.findById(id));
    }
    //get all MAP
    @GetMapping
    public ResponseEntity<List<Categoria>> findAll(){
        List<Categoria> categorias = categoriaService.findAll();
        if (categorias.isEmpty()) {
            ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(categorias);
    }
    //update PUT
    @PutMapping("{/id}")
    public ResponseEntity<Categoria> updateCategoria(@PathVariable(name = "id") Integer id,
                                                     @RequestBody Categoria categoria){
        Categoria updateCategoria = categoriaService.updateCategoria(id, categoria);
        return ResponseEntity.ok(updateCategoria);
    }
    //deletar DELETE
    public ResponseEntity<Void> removeCategoria(@PathVariable(name = "id") Integer id){
        if (!categoriaRepository.existsById(id)){
            return ResponseEntity.noContent().build();
        }
        categoriaRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
