package com.example.demorest_baozistore.repository; 

import org.springframework.data.jpa.repository.JpaRepository; 
import org.springframework.stereotype.Repository; 
import com.example.demorest_baozistore.model.Pedido;

@Repository 
public interface PedidoRepository extends JpaRepository<Pedido, Long>{
}