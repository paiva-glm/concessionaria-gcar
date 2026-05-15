package com.concessionaria.Gcar.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.concessionaria.Gcar.Dtos.createmodelodto;
import com.concessionaria.Gcar.Entitys.marcamodel;
import com.concessionaria.Gcar.Entitys.modelomodel;
import com.concessionaria.Gcar.Repositorys.modelorepository;

import lombok.var;


@Service
public class modeloservice {
    
    @Autowired
    private modelorepository modelorepository;
    @Autowired
    private marcaservice marcaservice;

    public modelomodel createmodelo(createmodelodto modelodto){

        modelomodel entity = new modelomodel();
        entity.setNome(modelodto.nome());
        marcamodel marca = marcaservice.findmarca(modelodto.marca());
        entity.setMarca(marca);

        modelomodel marcacriada = modelorepository.save(entity);
        return marcacriada;
    }

    public void deletedmodelo(String nome){
        
        var modelodelet = modelorepository.findByNome(nome);
        modelorepository.deleteById(modelodelet.getId());


        
    }

    public List<modelomodel> listarmodelo(){
        return modelorepository.findAll();
    }

    public List<modelomodel> findmodelo(String nome){
        List<modelomodel> modelofind = modelorepository.findByNomeIgnoreCase(nome);
        return modelofind;
    }

    public modelomodel findmodelo2 (String nome){
        modelomodel modelofind = modelorepository.findByNome(nome);
        return modelofind;
    }
}
