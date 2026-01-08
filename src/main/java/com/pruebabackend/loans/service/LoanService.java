package com.pruebabackend.loans.service;

import com.pruebabackend.loans.model.LoanRequest;
import com.pruebabackend.loans.repository.LoanRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service /** le dice a Spring que esta clase contiene lógica de 
negocio y puede inyectarse en otros lugares (como el controlador).**/
public class LoanService {

    private final LoanRepository repository;
        
    public LoanService(LoanRepository repository) {
        this.repository = repository;
    }
    
    // Método para crear un préstamo
    public LoanRequest createLoan(LoanRequest loanRequest) {
        return repository.save(loanRequest);
    }
    // Método para devolver todos los préstamos
      public List<LoanRequest> getAllLoans() {
        return repository.findAll();
    }

    // Método para buscar un préstamo por su ID
        public Optional<LoanRequest> getLoanById(Long id) {
        return repository.findById(id);
    }

    // Método para actualizar el estado de un préstamo
    public Optional<LoanRequest> updateLoanStatus(Long id, LoanRequest.Status newStatus) {
        Optional<LoanRequest> loanOpt = repository.findById(id); // buscamos el préstamo
        if (loanOpt.isPresent()) {                                // verificamos que exista
            LoanRequest loan = loanOpt.get();
            if (isValidStatusTransition(loan.getStatus(), newStatus)) { // comprobamos si el cambio es válido
                loan.setStatus(newStatus);                           // cambiamos el estado
                repository.update(loan);                             // guardamos el cambio
                return Optional.of(loan);                             // devolvemos el préstamo actualizado
            }
        }
        return Optional.empty();                                     // si no existe o no se puede cambiar
    }

     // Método para validar el servicio
     private boolean isValidStatusTransition(LoanRequest.Status current, LoanRequest.Status next) {
        return switch (current) {
            case PENDING -> next == LoanRequest.Status.APPROVED || next == LoanRequest.Status.REJECTED;
            case APPROVED -> next == LoanRequest.Status.CANCELLED;
            default -> false;
        };
     };
    }

