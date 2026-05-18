package com.DayDone.demo.repositorio;

import com.DayDone.demo.modelo.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Interfaz TareaRepositorio - Maneja el acceso a datos de Tarea.
 * JpaRepository nos da los metodos CRUD automaticamente.
 */
@Repository
public interface TareaRepositorio extends JpaRepository<Tarea, Integer> {

}