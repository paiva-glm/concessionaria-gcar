package com.concessionaria.Gcar.Dtos;

import com.concessionaria.Gcar.Entitys.enums.enumstatus;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class updateveiculodto {
    private Double preco;
    private Double quilometragem;
    private enumstatus status;
}
