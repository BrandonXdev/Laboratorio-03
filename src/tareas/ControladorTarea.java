/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tareas;

/**
 *
 * @author hilar
 */
public class ControladorTarea {
 private Tarea[] tareas;
    private int cantidad;

    public int getCantidad() {
        return cantidad;
    }
    
    public ControladorTarea() {
        this.tareas = new Tarea [20];
        this.cantidad = 0;
    }
    
      public void agregar(String descripcion) {

        if (cantidad < tareas.length) {

            tareas[cantidad] = new Tarea(descripcion);
            cantidad++;

        }

    }
       public void completar(int posicion) {

        tareas[posicion].setEstado("Completada");

    }
          public void eliminar(int posicion) {

         for (int i = posicion; i < cantidad - 1; i++) {

        tareas[i] = tareas[i + 1];

    }

    tareas[cantidad - 1] = null;

    cantidad--;

    }
           public Tarea obtener(int posicion) {
           return tareas[posicion];

    }
}
