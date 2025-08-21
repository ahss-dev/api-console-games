package com.consoles.games.consoles.games.services;

import com.consoles.games.consoles.games.entities.Categoria;
import com.consoles.games.consoles.games.repositories.CategoriaRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Service
public class CategoriaService {

    CategoriaRepository categoriaRepository;

    //criar categoria
    public Categoria addCategoria(Categoria categoria){
        return categoriaRepository.save(categoria);
    }

    //retornar categoria por id
    public Categoria findById(Integer id){
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Categoria não encontrada, verifique o id: " + id));
    }

    //retornar a lista de categorias
    public List<Categoria> findAll(){
        return categoriaRepository.findAll();
    }

    //atualizar a categoria
    public Categoria updateCategoria(Integer id, Categoria categoria){
        Categoria newCategoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Categoria não encontrada, verifique o id: " + id));
        //altera no banco de dados, nesse caso somente o nome
        newCategoria.setNome(categoria.getNome());
        //e salva no banco de dados
        return categoriaRepository.save(newCategoria);
    }

    //deletar a categoria
    public Categoria removeCategoria(Integer id){
        Categoria categoria = categoriaRepository.findById(id)
                        .orElseThrow(() -> new EntityNotFoundException("Categoria não encontrada, verifique o id: " + id));
        categoriaRepository.deleteById(id);
        return categoria;
    }
}
