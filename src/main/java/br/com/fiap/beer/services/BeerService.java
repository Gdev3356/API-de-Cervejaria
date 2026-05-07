package br.com.fiap.beer.services;

import br.com.fiap.beer.entities.Beer;
import br.com.fiap.beer.repositories.BeerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BeerService {

    private final BeerRepository repository;

    @Cacheable(value = "beers")
    public List<Beer> findAll() {
        return repository.findAll();
    }

    @Cacheable(value = "beers", key = "#id")
    public Beer findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cerveja não encontrada com ID: " + id));
    }

    @Cacheable(value = "beersByBrewery", key = "#breweryId")
    public List<Beer> findByBrewery(Long breweryId) {
        return repository.findByBreweryId(breweryId);
    }

    @CacheEvict(value = {"beers", "beersByBrewery"}, allEntries = true)
    public Beer save(Beer beer) {
        return repository.save(beer);
    }

    @CacheEvict(value = {"beers", "beersByBrewery"}, allEntries = true)
    public Beer update(Long id, Beer beerDetails) {
        Beer beer = findById(id);
        beer.setName(beerDetails.getName());
        beer.setDescription(beerDetails.getDescription());
        beer.setAlcoholContent(beerDetails.getAlcoholContent());
        beer.setHarmonization(beerDetails.getHarmonization());
        beer.setBrewery(beerDetails.getBrewery());
        return repository.save(beer);
    }

    @CacheEvict(value = {"beers", "beersByBrewery"}, allEntries = true)
    public void delete(Long id) {
        Beer beer = findById(id);
        repository.delete(beer);
    }
}