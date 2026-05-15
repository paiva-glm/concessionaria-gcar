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

import com.concessionaria.Gcar.Dtos.createmarcadto;
import com.concessionaria.Gcar.Entitys.marcamodel;
import com.concessionaria.Gcar.Services.marcaservice;



@RestController
@RequestMapping("marca")
public class marcacontroller {
    
    @Autowired
    private marcaservice marcaservice;

    @PostMapping("/criar")
    public ResponseEntity<marcamodel> criarmarca(@RequestBody createmarcadto marcadto){
        var marcaexiste = marcaservice.createmarca(marcadto);


        if (marcaexiste != null) {
            return ResponseEntity.ok(marcaexiste);
        }else{
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/deletar/{id}")
    private ResponseEntity<marcamodel> deletarmarca(@PathVariable("id") Long id){
        marcaservice.deletedmarca(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/procurar/{nome-marca}")
    private ResponseEntity<marcamodel> acharmarca(@PathVariable("nome-marca")String nome){
        var marcaexiste = marcaservice.findmarca(nome);

        if (marcaexiste != null){
            return ResponseEntity.ok(marcaexiste);
        }else{
            return ResponseEntity.notFound().build();
        }

    }
    @GetMapping("/listar")
    private ResponseEntity<List<marcamodel>> listarmarcas(){
        
        var listamarcas = marcaservice.listarmarcas();

        return ResponseEntity.ok(listamarcas);

    }
}
