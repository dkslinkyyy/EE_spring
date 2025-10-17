package se.dakowall.ee.spring.service;


import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("dev")
public class InMemoryService implements StudentService {
    @Override
    public String getStudentInfo(long id) {
        return "Hello from in memory (id = %s)".formatted(id);
    }
}
