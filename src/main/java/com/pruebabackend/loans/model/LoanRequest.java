package com.pruebabackend.loans.model;
import java.time.LocalDate; // Necesitamos la fecha para saber en qué momento se creó el préstamo.

// A continuación, definimos la clase y sus atributos.
public class LoanRequest {

    private Long id;               // ID único del préstamo
    private String name;           // Nombre del solicitante
    private Double amount;         // Importe solicitado
    private String currency;       // Divisa (EUR, USD…)
    private String documentId;     // Documento identificativo (DNI, NIE…)
    private LocalDate creationDate;// Fecha de creación
    private Status status;         // Estado del préstamo. 9ndica si está pendiente, aprobado o rechazado.

    public enum Status { PENDING, APPROVED, REJECTED, CANCELLED }
    // Con "enum" definimos un conjunto de valores posibles
    
    
    // Constructor vacío: necesario para cuando recibimos los datos desde JSON.
    public LoanRequest() {}
    
    // Creamos objetos
    public LoanRequest(Long id, String name, Double amount, String currency, String documentId, LocalDate creationDate) {
        this.id = id;
        this.name = name;
        this.amount = amount;
        this.currency = currency;
        this.documentId = documentId;
        this.creationDate = creationDate;
        this.status = Status.PENDING; // Al crear un préstamo, siempre empieza como PENDING
    }

    // Getters y Setters para cada atributo

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public String getDocumentId() { return documentId; }
    public void setDocumentId(String documentId) { this.documentId = documentId; }

    public LocalDate getCreationDate() { return creationDate; }
    public void setCreationDate(LocalDate creationDate) { this.creationDate = creationDate; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
}

/** Son necesarios para que Spring pueda mapear datos de JSON automáticamente y 
para manipular los objetos desde otros lugares (servicio, repositorio, controlador)**/
