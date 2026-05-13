package com.concessionaria.Gcar.Entitys;

import java.time.Year;

import com.concessionaria.Gcar.Entitys.enums.enumcombustivel;
import com.concessionaria.Gcar.Entitys.enums.enumdirecao;
import com.concessionaria.Gcar.Entitys.enums.enumstatus;
import com.concessionaria.Gcar.Entitys.enums.enumtipo;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tb_veiculos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class veiculosmodel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String nome,cor;
    private double preco, quilometragem;
    private Year ano_fabricado;
    @Enumerated(EnumType.STRING)
    private enumstatus status;
    @Enumerated(EnumType.STRING)
    private enumcombustivel combustivel;
    @Enumerated(EnumType.STRING)
    private enumtipo tipo;
    @Enumerated(EnumType.STRING)
    private enumdirecao direcao;
    @ManyToOne
    @JoinColumn(name = "marca_fk")
    private marcamodel marcav;
    @ManyToOne
    @JoinColumn(name = "modelo_fk")
    private modelomodel modelov;

}
