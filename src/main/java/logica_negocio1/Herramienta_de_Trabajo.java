/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica_negocio1;

/**
 *
 * @author MY ASUS TUF
 */
public class Herramienta_de_Trabajo {
    public String Nombre;
    private String identificacion_Herramienta;

    public Herramienta_de_Trabajo() {
    }

    public Herramienta_de_Trabajo(String Nombre, String identificacion_Herramienta) {
        this.Nombre = Nombre;
        this.identificacion_Herramienta = identificacion_Herramienta;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getIdentificacion_Herramienta() {
        return identificacion_Herramienta;
    }

    public void setIdentificacion_Herramienta(String identificacion_Herramienta) {
        this.identificacion_Herramienta = identificacion_Herramienta;
    }
    
}


    