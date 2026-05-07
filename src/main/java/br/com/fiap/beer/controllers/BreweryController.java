package br.com.fiap.beer.controllers;

import br.com.fiap.beer.entities.Brewery;
import br.com.fiap.beer.services.BreweryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/breweries")
@RequiredArgsConstructor
@Tag(name = "Cervejaria", description = "Gerenciamento de cervejarias")
public class BreweryController {

    private final BreweryService service;

    @GetMapping
    @Operation(summary = "Lista todas as cervejarias", description = "Retorna uma lista completa das cervejarias cadastradas no cache/banco.")
    public List<Brewery> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca cervejaria por ID", description = "Retorna os detalhes de uma cervejaria específica.")
    public ResponseEntity<Brewery> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Cadastra nova cervejaria", description = "Cria um novo registro de cervejaria e limpa o cache.")
    public Brewery create(@RequestBody Brewery brewery) {
        return service.save(brewery);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza cervejaria", description = "Atualiza os dados de uma cervejaria existente.")
    public ResponseEntity<Brewery> update(@PathVariable Long id, @RequestBody Brewery brewery) {
        return ResponseEntity.ok(service.update(id, brewery));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Remove cervejaria", description = "Exclui uma cervejaria do banco de dados e invalida o cache.")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}