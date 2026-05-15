package com.concessionaria.Gcar.Entitys;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tb_marca")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class marcamodel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String nome;
    private String pais_origem;
    private int qnt_veiculos, qnt_vendidos;
    @OneToMany(mappedBy = "marca")// uma marca pode ter muitos modelos
    @JsonIgnore
    private List <modelomodel> modelo;
    @OneToMany(mappedBy = "marca")
    @JsonIgnore
    private List <veiculosmodel> veiculo;

}
