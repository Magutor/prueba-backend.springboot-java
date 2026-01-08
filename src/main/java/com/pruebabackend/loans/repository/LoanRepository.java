package com.pruebabackend.loans.repository;

import com.pruebabackend.loans.model.LoanRequest; // Importamos la clase LoanRquest
import org.springframework.stereotype.Repository; 

import java.util.*; // para usar Map, HashMap, List, Optional.

@Repository //le dice a Spring que esta clase maneja datos y puede ser inyectada en otros lugares.
public class LoanRepository {

    private final Map<Long, LoanRequest> storage = new HashMap<>();
    private long idCounter = 1;

    // Método para guardar un nuevo préstamo
    public LoanRequest save(LoanRequest loanRequest) { 
        loanRequest.setId(idCounter++);
        storage.put(loanRequest.getId(), loanRequest);
        return loanRequest;
    }
    
    //Busca un préstamo por su id y devuelve un "Optional"
    public Optional<LoanRequest> findById(Long id) { 
        return Optional.ofNullable(storage.get(id));
    }

    // Devuelve todas las solicitudes existentes
    public List<LoanRequest> findAll() { 
        return new ArrayList<>(storage.values());
    }
    
    // Método para actualizar un préstamo existente
    public LoanRequest update(LoanRequest loanRequest) { 
        storage.put(loanRequest.getId(), loanRequest);
        return loanRequest;
    }
}