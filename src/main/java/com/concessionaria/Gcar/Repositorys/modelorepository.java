package com.concessionaria.Gcar.Repositorys;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.concessionaria.Gcar.Entitys.modelomodel;

@Repository
public interface modelorepository extends JpaRepository<modelomodel, Long>{
    List<modelomodel> findByNomeIgnoreCase(String nome);
    modelomodel findByNome(String nome);
}
