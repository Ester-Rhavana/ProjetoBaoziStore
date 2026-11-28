package com.ester.baozi_loja.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ester.baozi_loja.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

}