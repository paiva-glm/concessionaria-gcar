package com.concessionaria.Gcar.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.concessionaria.Gcar.Dtos.createmarcadto;
import com.concessionaria.Gcar.Entitys.marcamodel;
import com.concessionaria.Gcar.Repositorys.marcarepository;

@Service
public class marcaservice {
    
    @Autowired
    private marcarepository marcarepository;

    public marcamodel createmarca (createmarcadto marcadto){

        marcamodel entity = new marcamodel();

        entity.setNome(marcadto.nome());
        entity.setPais_origem(marcadto.pais());

        marcamodel marcacriada = marcarepository.save(entity);
        return marcacriada;
    }

    public marcamodel findmarca (String nome){
        
        marcamodel marcaexiste = marcarepository.findByNome(nome);

        if (marcaexiste != null) {
            return marcaexiste;
        }else{
            return null;
        }

    }

    public void deletedmarca(Long id){

        marcarepository.deleteById(id);
    }
    public List<marcamodel> listarmarcas(){
        
        return marcarepository.findAll();

    }


}
