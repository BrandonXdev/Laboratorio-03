/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package convertidorUnidad;

/**
 *
 * @author joanreciojimenez
 */
public class ControladorConversor {
    private ConversorTemperaturas conversor;
    private frmConversorUnidades frm;
    
    public ControladorConversor(frmConversorUnidades frm){
        this.conversor = new ConversorTemperaturas();
        this.frm = frm;
    }
    public void convertir(){
        double valor = frm.getValorSpinner();
        UnidadTemperatura origen = frm.getUnidadOrigen();
        UnidadTemperatura destino = frm.getUnidadDestino();
        double resultado = conversor.convertir(valor, origen, destino); 
        frm.mostrarResultado(resultado);
    }
}
