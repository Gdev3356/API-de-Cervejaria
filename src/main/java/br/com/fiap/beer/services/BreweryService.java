package br.com.fiap.beer.services;

import br.com.fiap.beer.entities.Brewery;
import br.com.fiap.beer.repositories.BreweryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BreweryService {

    private final BreweryRepository repository;

    @Cacheable(value = "breweries")
    public List<Brewery> findAll() {
        return repository.findAll();
    }

    @Cacheable(value = "breweries", key = "#id")
    public Brewery findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cervejaria não encontrada com ID: " + id));
    }

    @CacheEvict(value = "breweries", allEntries = true)
    public Brewery save(Brewery brewery) {
        return repository.save(brewery);
    }

    @CacheEvict(value = {"breweries", "beers"}, allEntries = true)
    public Brewery update(Long id, Brewery breweryDetails) {
        Brewery brewery = findById(id);
        brewery.setName(breweryDetails.getName());
        brewery.setCountry(breweryDetails.getCountry());
        return repository.save(brewery);
    }

    @CacheEvict(value = {"breweries", "beers"}, allEntries = true)
    public void delete(Long id) {
        Brewery brewery = findById(id);
        repository.delete(brewery);
    }
}