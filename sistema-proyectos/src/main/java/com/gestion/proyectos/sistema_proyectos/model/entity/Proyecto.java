package com.gestion.proyectos.sistema_proyectos.model.entity;

import com.gestion.proyectos.sistema_proyectos.model.embeddable.ContactoCliente;
import com.gestion.proyectos.sistema_proyectos.model.enums.EstadoProyecto;
import com.gestion.proyectos.sistema_proyectos.model.enums.Prioridad;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

@Entity
@Table(name= "proyectos")
public class Proyecto extends BaseEntity {
    private String nombre;
    private String descripcion;

    @Embedded
    private ContactoCliente contactoCliente;

    @Enumerated(EnumType.STRING)
    private EstadoProyecto estado;

    @Enumerated(EnumType.STRING)
    private Prioridad prioridad;
    
    public Proyecto () {}
    public String getNombre() {return nombre;}
    public void setNombre(String nombre) { this.nombre = nombre;}

    public String getDescripcion() { return descripcion;}
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public ContactoCliente getContactoCliente() {return contactoCliente;}
    public void setContactoCliente(ContactoCliente contactoCliente) {this.contactoCliente = contactoCliente;}

    public EstadoProyecto getEstado() {return estado;}
    public void setEstado(EstadoProyecto estado) {this.estado = estado;}

    public Prioridad getPrioridad() {return prioridad;}
    public void  setPrioridad(Prioridad prioridad) {this.prioridad = prioridad;}

}
