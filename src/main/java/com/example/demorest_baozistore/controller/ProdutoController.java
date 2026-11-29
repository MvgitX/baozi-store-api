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
import com.example.demorest_baozistore.model.Produto;
import com.example.demorest_baozistore.repository.ProdutoRepository;

@RestController 
@RequestMapping("/produtos") 
public class ProdutoController {
	
	@Autowired  
	private ProdutoRepository repository;
	
	@GetMapping 
	public List<Produto> listarTodos(){
		return repository.findAll();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Produto> buscarPorId(@PathVariable Long id){
		return repository.findById(id)
				.map(produto -> ResponseEntity.ok(produto))
				.orElse(ResponseEntity.notFound().build());
	}
	
	@PostMapping
	public ResponseEntity<Produto> criar(@RequestBody Produto produto){
		Produto produtoSalvo = repository.save(produto);
		return ResponseEntity.status(HttpStatus.CREATED).body(produtoSalvo);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> remover(@PathVariable Long id) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		repository.deleteById(id); 
		return ResponseEntity.noContent().build();
	}
}