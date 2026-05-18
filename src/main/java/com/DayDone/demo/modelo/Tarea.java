package com.DayDone.demo.modelo;

import jakarta.persistence.*;

/**
 * Clase Tarea - Entidad que representa una tarea en la base de datos.
 * Utiliza anotaciones de JPA/Hibernate para mapear con la tabla "tareas".
 */
@Entity
@Table(name = "tareas")
public class Tarea {

    // Identificador unico, se genera automaticamente
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // Titulo de la tarea
    private String titulo;

    // Descripcion detallada
    private String descripcion;

    // Fecha programada
    private String fecha;

    // Prioridad: Alta, Media, Baja
    private String prioridad;

    // Estado: Pendiente, En progreso, Completada
    private String estado;

    // Constructor vacio requerido por JPA
    public Tarea() {}

    // Constructor con parametros
    public Tarea(String titulo, String descripcion, String fecha, String prioridad, String estado) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.prioridad = prioridad;
        this.estado = estado;
    }

    // Getters
    public int getId()             { return id; }
    public String getTitulo()      { return titulo; }
    public String getDescripcion() { return descripcion; }
    public String getFecha()       { return fecha; }
    public String getPrioridad()   { return prioridad; }
    public String getEstado()      { return estado; }

    // Setters
    public void setId(int id)                  { this.id = id; }
    public void setTitulo(String titulo)        { this.titulo = titulo; }
    public void setDescripcion(String d)        { this.descripcion = d; }
    public void setFecha(String fecha)          { this.fecha = fecha; }
    public void setPrioridad(String prioridad)  { this.prioridad = prioridad; }
    public void setEstado(String estado)        { this.estado = estado; }
}