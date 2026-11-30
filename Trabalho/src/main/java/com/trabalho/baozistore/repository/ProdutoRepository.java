package com.trabalho.baozistore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.trabalho.baozistore.model.Produto;

@Repository
public interface ProdutoRepository extends JpaRepository <Produto, Long>{

}
