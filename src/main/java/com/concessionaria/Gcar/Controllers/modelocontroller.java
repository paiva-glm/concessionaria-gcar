package com.concessionaria.Gcar.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.concessionaria.Gcar.Dtos.createmodelodto;
import com.concessionaria.Gcar.Entitys.modelomodel;
import com.concessionaria.Gcar.Services.modeloservice;

import lombok.var;


@RestController
@RequestMapping("/modelo")
public class modelocontroller {
    
    @Autowired
    private modeloservice modeloservice;

    @PostMapping("/criar")
    public ResponseEntity<modelomodel> criarmodelo(@RequestBody createmodelodto modelodto){
        var modelo = modeloservice.createmodelo(modelodto);

        if (modelo != null) {
            return ResponseEntity.ok(modelo);
        }else{
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/deletar/{nome}")
    public ResponseEntity<modelomodel> deletarmodelo(@PathVariable("nome") String nome){

        modeloservice.deletedmodelo(nome);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/listar")
    public ResponseEntity<List<modelomodel>> listarmodelos() {
        
        var lista = modeloservice.listarmodelo();
        if (lista != null) {
            return ResponseEntity.ok(lista);
        }else{
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/procurar/{nome}")
    public ResponseEntity<List<modelomodel>> acharmodelo(@PathVariable("nome") String nome) {
        

        
        List<modelomodel> modeloachado = modeloservice.findmodelo(nome);
        System.out.println("Valor recebido no Controller: " + nome);
        
        if (modeloachado != null) {
            return ResponseEntity.ok(modeloachado);
        }else{
            return ResponseEntity.notFound().build();
        }
        
        
    }
    
    
}
