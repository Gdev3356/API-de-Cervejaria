package br.com.fiap.beer.data;

import br.com.fiap.beer.entities.Beer;
import br.com.fiap.beer.entities.Brewery;
import br.com.fiap.beer.services.BeerService;
import br.com.fiap.beer.services.BreweryService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class MockData {

    private final BeerService beerService;
    private final BreweryService breweryService;

    @PostConstruct
    public void init() {
        Brewery ambev = breweryService.save(Brewery.builder()
                .name("Ambev")
                .country("Brasil")
                .build());

        Brewery heineken = breweryService.save(Brewery.builder()
                .name("Heineken N.V.")
                .country("Holanda")
                .build());

        Brewery colorado = breweryService.save(Brewery.builder()
                .name("Cervejaria Colorado")
                .country("Brasil")
                .build());


        beerService.save(Beer.builder()
                .name("Brahma")
                .description("Chopp com sabor de cerveja refrescante.")
                .alcoholContent(4.8)
                .harmonization("Petiscos de boteco")
                .brewery(ambev)
                .build());

        beerService.save(Beer.builder()
                .name("Stella Artois")
                .description("Lager premium com amargor suave.")
                .alcoholContent(5.0)
                .harmonization("Frutos do mar")
                .brewery(ambev)
                .build());

        beerService.save(Beer.builder()
                .name("Heineken")
                .description("Cerveja puro malte refrescante.")
                .alcoholContent(5.0)
                .harmonization("Hambúrguer e Pizza")
                .brewery(heineken)
                .build());

        beerService.save(Beer.builder()
                .name("Lagunitas IPA")
                .description("IPA clássica com notas cítricas.")
                .alcoholContent(6.2)
                .harmonization("Comida mexicana")
                .brewery(heineken)
                .build());

        beerService.save(Beer.builder()
                .name("Indica")
                .description("India Pale Ale com rapadura.")
                .alcoholContent(7.0)
                .harmonization("Queijos fortes")
                .brewery(colorado)
                .build());

        beerService.save(Beer.builder()
                .name("Cauim")
                .description("Pilsen feita com mandioca.")
                .alcoholContent(4.5)
                .harmonization("Saladas e peixes brancos")
                .brewery(colorado)
                .build());
    }
}