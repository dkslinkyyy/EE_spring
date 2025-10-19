package se.dakowall.ee.spring.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import se.dakowall.ee.spring.model.Duck;


@Service
public class DefaultDuckService implements DuckService {

    private final WebClient webClient;

    public DefaultDuckService(WebClient webClient) {
        this.webClient = webClient;
    }

    @Override
    public Mono<Duck> getRandomDuck() {
        return webClient
                .get()
                .uri("/random")
                .retrieve()
                .bodyToMono(Duck.class);
    }
}
