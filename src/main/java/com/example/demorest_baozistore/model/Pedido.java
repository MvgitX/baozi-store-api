package com.example.demorest_baozistore.model; 

import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;


@Entity @Table(name = "tb_pedido") 
public class Pedido {
	
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY) 
	private Long id;
	
	@ManyToOne @JoinColumn(name = "cliente_id", nullable = false) 
	private Cliente cliente;
	
	@ManyToOne @JoinColumn(name = "produto_id", nullable = false) 
	private Produto produto;
	
	@Column(nullable = false) private 
	Integer quantidade;
	
	@Column(name = "data_pedido", nullable = false) 
	private LocalDateTime dataPedido;
	
	public Pedido() {
    }

    public Pedido(Long id, Cliente cliente, Produto produto,
                  Integer quantidade, LocalDateTime dataPedido) {
        this.id = id;
        this.cliente = cliente;
        this.produto = produto;
        this.quantidade = quantidade;
        this.dataPedido = dataPedido;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public LocalDateTime getDataPedido() {
        return dataPedido;
    }

    public void setDataPedido(LocalDateTime dataPedido) {
        this.dataPedido = dataPedido;
    }
	
	@PrePersist public void prePersist() {
		if (this.dataPedido == null) { 
			this.dataPedido = LocalDateTime.now(); 
		}
	}
}
