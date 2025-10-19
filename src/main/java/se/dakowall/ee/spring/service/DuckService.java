package se.dakowall.ee.spring.service;


import reactor.core.publisher.Mono;
import se.dakowall.ee.spring.model.Duck;

public interface DuckService {

    Mono<Duck> getRandomDuck();

}
