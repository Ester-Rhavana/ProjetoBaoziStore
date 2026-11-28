package com.ester.baozi_loja.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ester.baozi_loja.model.Cliente;


public interface ClienteRepository extends JpaRepository<Cliente, Long> {



}
