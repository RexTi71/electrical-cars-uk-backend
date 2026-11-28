package com.dominik.backend.service;

import com.dominik.backend.model.dto.ChargersResponse;
import com.dominik.backend.repository.ChargersRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChargersService {
    private final ChargersRepository repository;

    public ChargersService(ChargersRepository repository){
        this.repository = repository;
    }

    public List<ChargersResponse> getAllChargers(){
        return repository.findAll()
                .stream().map(res -> new ChargersResponse(
                        res.getId(),
                        res.getName(),
                        res.getLocalization()))
                .toList();
    }
}
