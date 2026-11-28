package com.ester.baozi_loja.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.ester.baozi_loja.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {



}
