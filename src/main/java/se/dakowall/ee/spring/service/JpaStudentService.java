package se.dakowall.ee.spring.service;


import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;


//@Primary - denna service hade kört först, då den säger till spring att denna service har prio i korta drag
@Profile("prod")
@Service
public class JpaStudentService implements StudentService {


    @Override
    public String getStudentInfo(long id) {
        return "Hello from JPA (id = %s)".formatted(id);
    }
}
