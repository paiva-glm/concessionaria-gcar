package com.concessionaria.Gcar.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.concessionaria.Gcar.Dtos.createveiculodto;
import com.concessionaria.Gcar.Dtos.updateveiculodto;
import com.concessionaria.Gcar.Entitys.marcamodel;
import com.concessionaria.Gcar.Entitys.modelomodel;
import com.concessionaria.Gcar.Entitys.veiculosmodel;
import com.concessionaria.Gcar.Repositorys.veiculosrepository;

import lombok.var;

@Service
public class veiculoservice {
    
    @Autowired
    private veiculosrepository veiculosrepository;
    @Autowired
    private marcaservice marcaservice;
    @Autowired
    private modeloservice modeloservice;

    public veiculosmodel createveiculo(createveiculodto createveiculodto){

        veiculosmodel entity = new veiculosmodel();
        entity.setNome(createveiculodto.getNome());
        entity.setCor(createveiculodto.getCor());
        entity.setPreco(createveiculodto.getPreco());
        entity.setQuilometragem(createveiculodto.getQuilometragem() != null ? createveiculodto.getQuilometragem() : 0.0);
        entity.setTipo(createveiculodto.getTipo());
        entity.setAno_fabricado(createveiculodto.getAno_fabricado());
        entity.setCombustivel(createveiculodto.getCombustivel());
        entity.setStatus(createveiculodto.getStatus());
        entity.setDirecao(createveiculodto.getDirecao());

        marcamodel marca = marcaservice.findmarca(createveiculodto.getMarca());
        modelomodel modelo = modeloservice.findmodelo2(createveiculodto.getModelo());

        entity.setMarca(marca);
        entity.setModelo(modelo);

        veiculosmodel veiculocriado = veiculosrepository.save(entity);

        return veiculocriado;

    }

    public List<veiculosmodel> listveiculos(createveiculodto createveiculodto){
        
        if (createveiculodto == null) {
            List<veiculosmodel> veiculos = veiculosrepository.findAll();
            return veiculos;
        }else{
            return veiculosrepository.buscarComFiltros(
            createveiculodto.getNome(),
            createveiculodto.getCor(),
            createveiculodto.getPreco(),
            createveiculodto.getQuilometragem(),
            createveiculodto.getAno_fabricado(),
            createveiculodto.getStatus(),
            createveiculodto.getCombustivel(),
            createveiculodto.getTipo(),
            createveiculodto.getDirecao(),
            createveiculodto.getMarca(),
            createveiculodto.getModelo()
        );

        }
        

    }

    public void deletedveiculo(Long id){
        veiculosrepository.deleteById(id);
    }
    
    public veiculosmodel attveiculo(Long id, updateveiculodto updateveiculodto){
        var veiculoencontrado = veiculosrepository.findById(id);

        if (veiculoencontrado != null) {
            var veiculoatt = veiculoencontrado.get();
            if (updateveiculodto.getPreco() != null) {
                veiculoatt.setPreco(updateveiculodto.getPreco());
            }
            if (updateveiculodto.getQuilometragem() != null) {
                veiculoatt.setQuilometragem(updateveiculodto.getQuilometragem());
            }
            if (updateveiculodto.getStatus() != null) {
                veiculoatt.setStatus(updateveiculodto.getStatus());
            }

            veiculosmodel veiculo = veiculosrepository.save(veiculoatt);
            return veiculo;
        }
        throw new RuntimeException("Veículo não encontrado com o ID: " + id);

    }
}
