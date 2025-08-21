package com.consoles.games.consoles.games.services;

import com.consoles.games.consoles.games.entities.Console;
import com.consoles.games.consoles.games.repositories.ConsoleRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConsoleService {

    private ConsoleRepository consoleRepository;

    @Autowired
    public ConsoleService(ConsoleRepository consoleRepository) {
        this.consoleRepository = consoleRepository;
    }

    //metodo para adicionar um console
    public Console addConsole(Console console){
        return consoleRepository.save(console);
    }

    //metodo para encontrar um console por id
    public Console findById(Integer id){
        return consoleRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Console não encontrado! Verifique o id: " + id));
    }

    //metodo para retornar a lista de consoles
    public List<Console> findAll (){
        return consoleRepository.findAll();
    }

    //metodo para deletar um console da lista
    public Console removeConsole(Integer id){
        Console console = consoleRepository.findById(id)
                        .orElseThrow(() -> new EntityNotFoundException("Console não encontrado! Verifique o id: " + id));
        consoleRepository.deleteById(id);
        return console;
    }

    //Metodo para atualizar um console existente
    public Console updateConsole(Integer id, Console newConsole){
        Console console = consoleRepository.findById(id)
                        .orElseThrow(() -> new EntityNotFoundException("Console não encontrado! Verifique o id: " + id));
        console.setNome(newConsole.getNome());
        return consoleRepository.save(console);
    }
}
