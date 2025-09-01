/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica_negocio1;

/**
 *
 * @author MY ASUS TUF
 */
public class empleado1 {
    public String Nombre;
    public String Apellido;
    private String identificacion;
    
    public Herramienta_de_Trabajo objHerramienta;

    public empleado1() {
    }

    public empleado1(String Nombre, String Apellido, String identificacion, Herramienta_de_Trabajo objHerramienta) {
        this.Nombre = Nombre;
        this.Apellido = Apellido;
        this.identificacion = identificacion;
        this.objHerramienta = objHerramienta;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getApellido() {
        return Apellido;
    }

    public void setApellido(String Apellido) {
        this.Apellido = Apellido;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public Herramienta_de_Trabajo getObjHerramienta() {
        return objHerramienta;
    }

    public void setObjHerramienta(Herramienta_de_Trabajo objHerramienta) {
        this.objHerramienta = objHerramienta;
    }
    
    
}
