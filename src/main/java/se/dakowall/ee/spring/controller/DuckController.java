package se.dakowall.ee.spring.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;
import se.dakowall.ee.spring.model.Duck;
import se.dakowall.ee.spring.service.DuckService;

@RestController
public class DuckController {

    private final DuckService duckService;

    public DuckController(DuckService duckService) {
        this.duckService = duckService;
    }

    @GetMapping("/duck/random")
    public Mono<ResponseEntity<Duck>> getRandomDuck() {
        return duckService
                .getRandomDuck()
                .map(ResponseEntity::ok);
    }
}
