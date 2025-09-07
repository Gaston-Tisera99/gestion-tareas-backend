package com.udemy.gestiontareas.gestion_tareas_backend.repositories;

import com.udemy.gestiontareas.gestion_tareas_backend.entities.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TareaRepository extends JpaRepository<Tarea, Long> {
}
