package com.concessionaria.Gcar.Entitys;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity //tranforma uma classe em tabela
@Table(name = "tb_modelo")//da o nome a tabela do banco de dados
@Getter//gera um getter oculto
@Setter//gera um setter oculto
@NoArgsConstructor//gera um construtor sem argumentos oculto
@AllArgsConstructor// gera um construtor com argumentos oculto
public class modelomodel {

    @Id//tranforma o atributo em um id tabela
    @GeneratedValue(strategy = GenerationType.IDENTITY)//gera automaticamente o id
    private long id;
    @ManyToOne// um modelos podem ter uma unica marca
    @JoinColumn(name = "marca_fk")
    private marcamodel marcam;
    @OneToMany(mappedBy = "modelov")
    private List<veiculosmodel> veiculo;

}
