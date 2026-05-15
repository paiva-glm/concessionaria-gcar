package com.concessionaria.Gcar.Dtos;

import java.time.Year;


import com.concessionaria.Gcar.Entitys.enums.enumcombustivel;
import com.concessionaria.Gcar.Entitys.enums.enumdirecao;
import com.concessionaria.Gcar.Entitys.enums.enumstatus;
import com.concessionaria.Gcar.Entitys.enums.enumtipo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class createveiculodto {
    
    private String nome;
    private String cor;
    private Double preco;
    private Double quilometragem;
    private Year ano_fabricado;
    private enumstatus status;
    private enumcombustivel combustivel;
    private enumtipo tipo;
    private enumdirecao direcao;
    private String marca;
    private String modelo;

}
