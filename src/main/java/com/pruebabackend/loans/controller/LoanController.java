package com.pruebabackend.loans.controller;

import com.pruebabackend.loans.model.LoanRequest;
import com.pruebabackend.loans.service.LoanService;
import org.springframework.http.ResponseEntity; // permite devolver respuestas HTTP completas.
import org.springframework.web.bind.annotation.*; /**Contiene todas las anotaciones que usamos 
para crear controladores web en Spring Boot**/

import java.util.List;

@RestController // le dice a Spring que esta clase recibe peticiones REST y devuelve JSON.
@RequestMapping("/api/loans") //define la ruta base de todos los endpoints de este controlador.
public class LoanController {

    private final LoanService service;

    public LoanController(LoanService service) {
        this.service = service;
    }
    // Endpoint para crear préstamos
    @PostMapping // indica que responde a POST /api/loans
    public ResponseEntity<LoanRequest> createLoan(@RequestBody LoanRequest loanRequest) {
        return ResponseEntity.ok(service.createLoan(loanRequest));
    }

    // Endpoint para obtener todos los préstamos
    @GetMapping
    public ResponseEntity<List<LoanRequest>> getAllLoans() {
        return ResponseEntity.ok(service.getAllLoans());
    }

    // Endpoint para obtener un préstamo por su ID
    @GetMapping("/{id}")
    public ResponseEntity<LoanRequest> getLoanById(@PathVariable Long id) {
        return service.getLoanById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Endpoint para actualizar estado del préstamo
        @PatchMapping("/{id}/status")
    public ResponseEntity<LoanRequest> updateLoanStatus(@PathVariable Long id, @RequestParam LoanRequest.Status status) {
        return service.updateLoanStatus(id, status)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.badRequest().build());
    }
}
