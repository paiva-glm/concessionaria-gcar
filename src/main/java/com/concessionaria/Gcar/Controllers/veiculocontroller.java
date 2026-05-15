package com.concessionaria.Gcar.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.concessionaria.Gcar.Dtos.createveiculodto;
import com.concessionaria.Gcar.Dtos.updateveiculodto;
import com.concessionaria.Gcar.Entitys.veiculosmodel;
import com.concessionaria.Gcar.Services.veiculoservice;

import lombok.var;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;






@RestController
@RequestMapping("/veiculo")
public class veiculocontroller {
    @Autowired
    private veiculoservice veiculoservice;

    @PostMapping("/criar")
    public ResponseEntity<veiculosmodel> criarveiculo(@RequestBody @Validated createveiculodto createveiculo) {
        
        var veiculocriado = veiculoservice.createveiculo(createveiculo);
        
        return ResponseEntity.ok(veiculocriado);
    }
    @GetMapping("/listar")
    public ResponseEntity<List<veiculosmodel>> listar(createveiculodto createveiculodto) {
        
        var veiculocriado = veiculoservice.listveiculos(createveiculodto);
        
        return ResponseEntity.ok(veiculocriado);
    }
    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<Void> deletarveiculo(@PathVariable("id") Long id){
        veiculoservice.deletedveiculo(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/atualizar/{id}")
    public ResponseEntity<veiculosmodel> atualizar(@PathVariable("id") Long id,updateveiculodto updateveiculodto ) {
        veiculosmodel veiculoatualizado = veiculoservice.attveiculo(id, updateveiculodto);
        return ResponseEntity.ok(veiculoatualizado);
    }
    
    
}
