package com.udemy.gestiontareas.gestion_tareas_backend.services;

import com.udemy.gestiontareas.gestion_tareas_backend.entities.Tarea;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


public interface TareaService {

    List<Tarea> getAllTareas();

    Optional<Tarea> getTareaById(Long id);

    Tarea createTarea(Tarea tarea);

    Tarea updateTarea(Long id, Tarea tarea);

    void deleteTarea(Long id);
}
