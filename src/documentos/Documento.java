/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package documentos;

/**
 *
 * @author brand
 */
public class Documento {
    
    private String nombre;
    private String ruta;
    private String contenido;
    private boolean guardado;

    public String getNombre() {
        return nombre;
    }

    public String getRuta() {
        return ruta;
    }

    public String getContenido() {
        return contenido;
    }

    public boolean isGuardado() {
        return guardado;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
        //this.guardado = false;
    }

    public Documento() {
        this.nombre = "";
        this.ruta = "";
        this.contenido = "";
        this.guardado = false;
    }
    
    public void guardarArchivo(String nombre, String ruta){
        this.nombre = nombre;
        this.ruta = ruta;
        this.guardado = true;
    }
    
    public void abrirArchivo(String nombre, String ruta, String contenido){
        this.nombre = nombre;
        this.ruta = ruta;
        this.contenido = contenido;
        this.guardado = true;
    }
    
    
    
    
    
}
