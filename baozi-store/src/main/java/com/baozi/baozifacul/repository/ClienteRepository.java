package com.baozi.baozifacul.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.baozi.baozifacul.model.Cliente;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

}