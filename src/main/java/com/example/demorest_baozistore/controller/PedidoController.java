package com.example.demorest_baozistore.controller;

import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.ResponseEntity; 
import org.springframework.web.bind.annotation.DeleteMapping; 
import org.springframework.web.bind.annotation.GetMapping; 
import org.springframework.web.bind.annotation.PathVariable; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RestController; 
import com.example.demorest_baozistore.model.Cliente;
import com.example.demorest_baozistore.model.Pedido;
import com.example.demorest_baozistore.model.Produto;
import com.example.demorest_baozistore.repository.ClienteRepository;
import com.example.demorest_baozistore.repository.PedidoRepository;
import com.example.demorest_baozistore.repository.ProdutoRepository;

@RestController 
@RequestMapping("/pedidos") 
public class PedidoController {
	
	@Autowired 
	private PedidoRepository pedidoRepository; 
	
	@Autowired 
	private ClienteRepository clienteRepository; 
	
	@Autowired 
	private ProdutoRepository produtoRepository;
	
	@GetMapping 
	public List<Pedido> listarTodos(){
		return pedidoRepository.findAll();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Pedido> buscarPorId(@PathVariable Long id){
		return pedidoRepository.findById(id)
				.map(pedido -> ResponseEntity.ok(pedido))
				.orElse(ResponseEntity.notFound().build());
	}
	
	@PostMapping
	public ResponseEntity<Pedido> criar(@RequestBody Pedido pedido){
		// Valida se o cliente e o produto existem no banco de dados antes de salvar 
		if (pedido.getCliente() == null || pedido.getCliente().getId() == null ||
			!clienteRepository.existsById(pedido.getCliente().getId())) { 
			return ResponseEntity.badRequest().build(); 
		}
	
		if (pedido.getProduto() == null || pedido.getProduto().getId() == null ||
			!produtoRepository.existsById(pedido.getProduto().getId())) { 
			return ResponseEntity.badRequest().build(); 
		}

		Cliente clienteCompleto = clienteRepository.findById(pedido.getCliente().getId()).get();
		Produto produtoCompleto = produtoRepository.findById(pedido.getProduto().getId()).get();
		
		pedido.setCliente(clienteCompleto); 
		pedido.setProduto(produtoCompleto);
		
		Pedido pedidoSalvo = pedidoRepository.save(pedido); 
		return ResponseEntity.status(HttpStatus.CREATED).body(pedidoSalvo);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> remover(@PathVariable Long id) {
		if (!pedidoRepository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		pedidoRepository.deleteById(id); 
		return ResponseEntity.noContent().build();
	}
}
