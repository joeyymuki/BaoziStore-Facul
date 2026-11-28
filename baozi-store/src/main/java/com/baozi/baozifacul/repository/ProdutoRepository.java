package com.baozi.baozifacul.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.baozi.baozifacul.model.Produto;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

}
