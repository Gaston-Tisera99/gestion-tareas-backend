    package com.udemy.gestiontareas.gestion_tareas_backend.entities;

    import com.fasterxml.jackson.annotation.JsonManagedReference;
    import jakarta.persistence.*;
    import lombok.*;

    @Entity
    @Table(name = "tarea")
    @Access(AccessType.FIELD)
    @Getter @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @ToString
    public class Tarea {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(name = "titulo", nullable = false)
        private String titulo;

        @Column(name = "descripcion")
        private String descripcion;

        @Column(name = "completado", nullable = false)
        private Boolean completado = false;

        // Constructor manual para inicializar completado
        public Tarea(String titulo, String descripcion) {
            this.titulo = titulo;
            this.descripcion = descripcion;
            this.completado = false;
        }
    }




