package com.consoles.games.consoles.games.controllers;

import com.consoles.games.consoles.games.entities.Console;
import com.consoles.games.consoles.games.repositories.ConsoleRepository;
import com.consoles.games.consoles.games.services.ConsoleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/consoles")
public class ConsoleController {

    private final ConsoleService consoleService;
    private final ConsoleRepository consoleRepository;

    public ConsoleController(ConsoleService consoleService, ConsoleRepository consoleRepository) {
        this.consoleService = consoleService;
        this.consoleRepository = consoleRepository;
    }

    @PostMapping
    public ResponseEntity<Console> addConsole(@RequestBody Console console){
        Console savedConsole = consoleService.addConsole(console);
        URI location = URI.create("/consoles/" + savedConsole.getId());
        return ResponseEntity.created(location).body(savedConsole);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Console> findById(@PathVariable(name = "id") Integer id){
        return ResponseEntity.ok(consoleService.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<Console>> findAll(){
        List<Console> consoles = consoleService.findAll();
        if (consoles.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(consoles);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable(name = "id") Integer id){
        if (!consoleRepository.existsById(id)){
            return ResponseEntity.notFound().build();
        }
        consoleRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping
    public ResponseEntity<Console> updateConsole(@PathVariable(name = "id") Integer id,
                                              @RequestBody Console console){
        Console updateConsole = consoleService.updateConsole(id, console);
        return ResponseEntity.ok(updateConsole);
    }
}
