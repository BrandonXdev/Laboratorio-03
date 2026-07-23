/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package documentos;

import java.awt.Color;
import java.awt.Font;
import java.io.File;
import javax.swing.JColorChooser;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;


/**
 *
 * @author brand
 */
public class ControladorDocumento {
    private Documento documento;

    public ControladorDocumento() {
        this.documento = new Documento();
    }
    
    public void abrirDocumento(JFrame ventana){    
        JFileChooser selector = new JFileChooser();
        int resultado = selector.showOpenDialog(null);
        
        if(resultado == JFileChooser.APPROVE_OPTION){  
            File archivo = selector.getSelectedFile();
              documento.abrirArchivo(archivo.getName(), archivo.getAbsolutePath(), "");
              ventana.setTitle("Documento abierto: " + archivo.getAbsolutePath());
    }
}


    public void guardarDocumento(JFrame ventana){      
        JFileChooser selector = new JFileChooser();
        int resultado = selector.showSaveDialog(null);
        
        if(resultado == JFileChooser.APPROVE_OPTION){
             File archivo = selector.getSelectedFile();
             documento.guardarArchivo(archivo.getName(), archivo.getAbsolutePath());
             ventana.setTitle("Documento guardado: " + archivo.getAbsolutePath());
    }     
}


    public void salir(){
        int opcion = JOptionPane.showConfirmDialog(null,
            "¿Desea salir de la aplicación?",
            "Confirmar salida",
            JOptionPane.YES_NO_OPTION);
        
        if(opcion == JOptionPane.YES_OPTION){   
            System.exit(0);
    }
}


    public void copiar(JTextArea txtArea){
        txtArea.copy();
        

    }


    public void cortar(JTextArea txtArea){
        txtArea.cut();

    }


    public void pegar(JTextArea txtArea){
        txtArea.paste();

    }


    public void aplicarNegrita(JTextArea txtArea){
        Font fuenteActual = txtArea.getFont();
        txtArea.setFont(new Font(fuenteActual.getName(), Font.BOLD, fuenteActual.getSize()));
    }


    public void aplicarCursiva(JTextArea txtArea){
         Font fuenteActual = txtArea.getFont();
    txtArea.setFont(new Font(fuenteActual.getName(), Font.ITALIC, fuenteActual.getSize()));
    }


    public void cambiarColorFondo(JTextArea txtArea){
         Color color = JColorChooser.showDialog(null,
            "Seleccione un color", Color.WHITE);
         
         if(color != null){
             txtArea.setBackground(color);
    }

    }


    public void cambiarColorLetra(JTextArea txtArea){

    Color color = JColorChooser.showDialog(null, "Seleccione un color", Color.BLACK);
  
    if(color != null){
           txtArea.setForeground(color);

    }

}
    
    
}
