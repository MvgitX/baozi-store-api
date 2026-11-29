package com.example.demorest_baozistore.controller;

import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity; 
import org.springframework.web.bind.annotation.DeleteMapping; 
import org.springframework.web.bind.annotation.GetMapping; 
import org.springframework.web.bind.annotation.PathVariable; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RestController; 
import com.example.demorest_baozistore.model.Cliente;
import com.example.demorest_baozistore.repository.ClienteRepository;

@RestController 
@RequestMapping("/clientes") 
public class ClienteController {
	
	@Autowired 
	private ClienteRepository repository;
	
	@GetMapping 
	public List<Cliente> listarTodos(){
		return repository.findAll();
	}
	
	@GetMapping("/{id}") 
	public ResponseEntity<Cliente> buscarPorId(@PathVariable Long id){
		return repository.findById(id)
				.map(cliente -> ResponseEntity.ok(cliente))
				.orElse(ResponseEntity.notFound().build());
	}
	
	@PostMapping 
	public ResponseEntity<Cliente> criar(@RequestBody Cliente cliente){
		Cliente clienteSalvo = repository.save(cliente);
		return ResponseEntity.status(HttpStatus.CREATED).body(clienteSalvo);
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