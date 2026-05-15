package com.concessionaria.Gcar.Repositorys;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.concessionaria.Gcar.Entitys.modelomodel;
import com.concessionaria.Gcar.Entitys.veiculosmodel;
import com.concessionaria.Gcar.Entitys.enums.enumcombustivel;
import com.concessionaria.Gcar.Entitys.enums.enumdirecao;
import com.concessionaria.Gcar.Entitys.enums.enumstatus;
import com.concessionaria.Gcar.Entitys.enums.enumtipo;

@Repository
public interface veiculosrepository extends JpaRepository<veiculosmodel, Long> {
    veiculosmodel findByNome(String nome);
    List<modelomodel> findByNomeIgnoreCase(String nome);

    @Query("""
        SELECT v FROM veiculosmodel v 
        WHERE (:nome IS NULL OR v.nome LIKE CONCAT('%', :nome, '%')) 
        AND (:cor IS NULL OR v.cor = :cor) 
        AND (:preco IS NULL OR v.preco <= :preco) 
        AND (:km IS NULL OR v.quilometragem <= :km) 
        AND (:ano IS NULL OR v.ano_fabricado = :ano) 
        AND (:status IS NULL OR v.status = :status) 
        AND (:combustivel IS NULL OR v.combustivel = :combustivel) 
        AND (:tipo IS NULL OR v.tipo = :tipo) 
        AND (:direcao IS NULL OR v.direcao = :direcao) 
        AND (:marca IS NULL OR v.marca.nome LIKE CONCAT('%', :marca, '%')) 
        AND (:modelo IS NULL OR v.modelo.nome LIKE CONCAT('%', :modelo, '%'))
    """)
    List<veiculosmodel> buscarComFiltros(
            @Param("nome") String nome,
            @Param("cor") String cor,
            @Param("preco") Double preco,
            @Param("km") Double km,
            @Param("ano") java.time.Year ano,
            @Param("status") enumstatus status,
            @Param("combustivel") enumcombustivel combustivel,
            @Param("tipo") enumtipo tipo,
            @Param("direcao") enumdirecao direcao,
            @Param("marca") String marca,
            @Param("modelo") String modelo
    );
}
