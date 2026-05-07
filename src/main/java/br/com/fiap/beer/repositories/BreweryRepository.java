package br.com.fiap.beer.repositories;

import br.com.fiap.beer.entities.Brewery;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BreweryRepository extends JpaRepository<Brewery, Long> {
}