/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica_negocio;

/**
 *
 * @author MY ASUS TUF
 */
public class Estudiante {
    public String nombre_Estudiante;
    public String apellido;
    private String Identificacion;
    public Materia objmateria;

    public Estudiante() {
    }

    public Estudiante(String nombre_Estudiante, String apellido, String Identificacion, Materia objmateria) {
        this.nombre_Estudiante = nombre_Estudiante;
        this.apellido = apellido;
        this.Identificacion = Identificacion;
        this.objmateria = objmateria;
    }

    public String getNombre_Estudiante() {
        return nombre_Estudiante;
    }

    public void setNombre(String nombre) {
        this.nombre_Estudiante = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getIdentificacion() {
        return Identificacion;
    }

    public void setIdentificacion(String Identificacion) {
        this.Identificacion = Identificacion;
    }

    public Materia getObjmateria() {
        return objmateria;
    }

    public void setObjmateria(Materia objmateria) {
        this.objmateria = objmateria;
    }
    
    
 
    
}
