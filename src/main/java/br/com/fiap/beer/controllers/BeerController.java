package br.com.fiap.beer.controllers;

import br.com.fiap.beer.entities.Beer;
import br.com.fiap.beer.services.BeerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/beers")
@RequiredArgsConstructor
@Tag(name = "Cervejas", description = "Gerenciamento de cervejas")
public class BeerController {

    private final BeerService service;

    @GetMapping
    @Operation(summary = "Lista todas as cervejas", description = "Retorna uma lista de todas as cervejas.")
    public List<Beer> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca cerveja por ID", description = "Retorna os detalhes de uma cerveja específica.")
    public ResponseEntity<Beer> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @GetMapping("/brewery/{id}")
    @Operation(summary = "Lista cervejas por cervejaria", description = "Filtra e retorna todas as cervejas vinculadas a um ID de cervejaria.")
    public List<Beer> getByBrewery(@PathVariable Long id) {
        return service.findByBrewery(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Cadastra nova cerveja", description = "Cria um novo registro de cerveja associado a uma cervejaria.")
    public Beer create(@RequestBody Beer beer) {
        return service.save(beer);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza cerveja", description = "Atualiza os dados de uma cerveja existente.")
    public ResponseEntity<Beer> update(@PathVariable Long id, @RequestBody Beer beer) {
        return ResponseEntity.ok(service.update(id, beer));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Remove cerveja", description = "Exclui uma cerveja e limpa os caches relacionados.")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}