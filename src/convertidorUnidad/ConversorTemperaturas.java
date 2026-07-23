    /*
     * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
     * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
     */
    package convertidorUnidad;

import static convertidorUnidad.UnidadTemperatura.CELSIUS;
import static convertidorUnidad.UnidadTemperatura.FAHRENHEIT;
import static convertidorUnidad.UnidadTemperatura.KELVIN;
import static convertidorUnidad.UnidadTemperatura.RANKINE;

    /**
     *
     * @author joanreciojimenez
     */
    public class ConversorTemperaturas {
        private double convertirCelsius(double valor,UnidadTemperatura unidad){
            switch (unidad) {
                case CELSIUS:
                    return valor;
                case FAHRENHEIT:
                    return (valor - 32)*5.0/9.0;
                case KELVIN:
                    return valor - 273.15;
                case RANKINE:
                    return (valor - 491.67) * 5.0 / 9.0;
                default:
                    return valor;
            }
        }
    private double celsiusAotros(double celsius,UnidadTemperatura unidad){
        switch (unidad) {
            case CELSIUS:
                return celsius;
            case FAHRENHEIT:
                return celsius * 9.0 / 5.0 + 32;
            case KELVIN:
                return celsius + 273.15;
            case RANKINE:
                return (celsius + 273.15) * 9.0 / 5.0;
            default:
                return celsius;
        }
    }  
    
    public double convertir(double tempIni, UnidadTemperatura unidConv, UnidadTemperatura unidFin){
        double celsius = convertirCelsius(tempIni, unidConv);
        return celsiusAotros(celsius, unidFin);
    }
        
        
}
 


