package com.dominik.backend.service;

import com.dominik.backend.model.dto.ChargerResponse;
import com.dominik.backend.model.entity.Charger;
import com.dominik.backend.repository.ChargersRepository;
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
                .stream().map(res -> new ChargerResponse(
                        res.getId(),
                        res.getName(),
                        res.getLocalization()))
                .toList();
    }
    public Charger getChargerById(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Charger not found"));
    }
}
