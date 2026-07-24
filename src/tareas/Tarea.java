/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tareas;

/**
 *
 * @author hilar
 */
public class Tarea {
    private String descripcion;
    private String estado;

    public String getDescripcion() {
        return descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    } 
    
    public Tarea(String descripcion) {
        this.descripcion = descripcion;
        this.estado = "Pendiente";
    }
    
      @Override
    public String toString() {
        return descripcion + " - " + estado;
    }

}
