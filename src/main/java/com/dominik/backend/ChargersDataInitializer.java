package com.dominik.backend;

import com.dominik.backend.model.entity.Chargers;
import com.dominik.backend.repository.ChargersRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ChargersDataInitializer implements CommandLineRunner {
    private final ChargersRepository repository;
    public ChargersDataInitializer(ChargersRepository repository){
        this.repository = repository;
    }
    @Override
    public void run(String... args) throws Exception {
        if(!repository.findAll().isEmpty()){
            return;
        }
        List<Chargers> chargers = List.of(
                new Chargers(null, "lnd","London"),
                new Chargers(null, "bgh","Birmingham"),
                new Chargers(null, "dvr","Dover")
        );
        repository.saveAll(chargers);
    }
}
