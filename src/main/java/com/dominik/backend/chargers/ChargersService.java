package com.dominik.backend.chargers;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class ChargersService {
    private final ChargersRepository repository;

    public ChargersService(ChargersRepository repository){
        this.repository = repository;
    }

    public List<ChargerResponse> getAllChargers(){
        return repository.findAll()
                .stream().map(charger -> new ChargerResponse(
                        charger.getId(),
                        charger.getName(),
                        charger.getLocalization()))
                .toList();
    }

    public Charger getChargerById(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Charger not found"));
    }
}
