package com.concessionaria.Gcar.Repositorys;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.concessionaria.Gcar.Entitys.marcamodel;

@Repository
public interface marcarepository extends JpaRepository<marcamodel, Long>{
    marcamodel findByNome(String nome);
    List<marcamodel> findByNomeIgnoreCase(String nome);
}
