package com.Pupuseria_Laboratorio4.models;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "categorias") // Coincide con la tabla que espera el controlador y la lógica
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String nombre;

    // Relación bidireccional: Una categoría puede tener muchas pupusas asociadas
    @OneToMany(mappedBy = "categoria", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Pupusa> pupusas;

    // Constructor vacío (Obligatorio para JPA)
    public Categoria() {
    }

    // Constructor con parámetros
    public Categoria(Long id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Pupusa> getPupusas() {
        return pupusas;
    }

    public void setPupusas(List<Pupusa> pupusas) {
        this.pupusas = pupusas;
    }
}