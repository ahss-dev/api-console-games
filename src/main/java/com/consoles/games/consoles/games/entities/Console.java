package com.consoles.games.consoles.games.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

//O lombok cria os métodos em tempo de execução: construtores com e sem argumentos
//e os getters e setters da classe
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder

//O spring reconhece essa classe como uma entidade
@Entity(name = "console")
public class Console {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nome;

}
