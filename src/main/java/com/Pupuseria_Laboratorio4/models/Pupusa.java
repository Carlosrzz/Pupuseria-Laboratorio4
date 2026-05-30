package com.Pupuseria_Laboratorio4.models;

import jakarta.persistence.*;

@Entity
@Table(name = "pupusas")
public class Pupusa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false)
    private Double precio;

    // Relación Muchos a Uno: Muchas pupusas pertenecen a una Categoría (Tipo de masa)
    @ManyToOne
    @JoinColumn(name = "id_categoria", nullable = false) // Clave foránea en la tabla pupusas
    private Categoria categoria;

    // Constructor vacío (Obligatorio para JPA)
    public Pupusa() {
    }

    // Constructor con parámetros
    public Pupusa(Long id, String nombre, Double precio, Categoria categoria) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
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

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
}