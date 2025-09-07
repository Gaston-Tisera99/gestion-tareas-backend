package com.udemy.gestiontareas.gestion_tareas_backend.controllers;

import com.udemy.gestiontareas.gestion_tareas_backend.entities.Tarea;
import com.udemy.gestiontareas.gestion_tareas_backend.services.TareaService;
import org.apache.coyote.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tareas")

public class TareaController {

    private static final Logger logger = LoggerFactory.getLogger(TareaController.class);

    @Autowired
    private TareaService tareaService;

    @GetMapping
    public List<Tarea> listarTareas(){
        return tareaService.getAllTareas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tarea> listarTareaPorId(@PathVariable Long id){
        Optional<Tarea> tarea = tareaService.getTareaById(id);
        return tarea.map(value ->ResponseEntity.ok().body(value))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/crear")
    public ResponseEntity<Tarea> guardarTarea(@RequestBody Tarea tarea){
     /*   if(tarea.getTitulo() == null || tarea.getDescripcion() == null || tarea.getCompletado() == null){
                throw new IllegalArgumentException("Los valores titulos, descripcion o compleatado no puede ser nulos");
        }*/
            logger.info("Tarea a agregar: " + tarea);
            Tarea tareaGuardada = this.tareaService.createTarea(tarea);
            return ResponseEntity.status(HttpStatus.CREATED).body(tareaGuardada);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tarea> actualizarTarea(@PathVariable Long id, @RequestBody Tarea tarea){
        Tarea tareaUpdate = tareaService.updateTarea(id, tarea);
        if(tareaUpdate != null){
            return ResponseEntity.ok().body(tareaUpdate);
        }
        else{
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarTarea(@PathVariable Long id){
        Optional<Tarea> tarea = tareaService.getTareaById(id);
        if(tarea.isPresent()){
            tareaService.deleteTarea(id);
            return ResponseEntity.ok("La tarea ha sido eliminado con exito");
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Error: la tarea con id: " + id + " no existe");
        }
    }
 }
