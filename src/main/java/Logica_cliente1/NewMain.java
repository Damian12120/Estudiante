/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package logica_cliente1;

import logica_negocio1.empleado1;
import logica_negocio1.Herramienta_de_Trabajo;
import java.util.Scanner;


/**
 *
 * @author MY ASUS TUF
 */
public class NewMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner Sc=new Scanner (System.in);
       
       
       //LLamar a los objetos herramienta de trabajo
       String nombre;
       String identificacion_Herramienta;
       
       //llamar a los elementos empleado
       
       String Nombre;
       String apellido;
       String Identificacion;
       //preguntamos al usuario
               
        System.out.println("ingrese el nombre");
        nombre= Sc.nextLine();
        System.out.println("ingrese la identificacion");
        identificacion_Herramienta =Sc.nextLine();
        
        Herramienta_de_Trabajo objHerramienta = new Herramienta_de_Trabajo(nombre,identificacion_Herramienta);
        
        System.out.println("ingrese el nombre del empleado");
        Nombre=Sc.nextLine();
        System.out.println("ingrese el apellido del empleado");
        apellido=Sc.nextLine();
        System.out.println("ingrese la identificacion del empleado");
        Identificacion =Sc.nextLine();
            Sc.nextLine();
            
            //llamamos a los objetos herramienta de trabajo empleado
         empleado1 objempleado1= new empleado1(Nombre,apellido,Identificacion,objHerramienta);   
         
         //mostar en pantalla
         System.out.println("El nombre es : "+objempleado1.getObjHerramienta().getNombre());
         System.out.println("La identificacion es:"+objempleado1.getObjHerramienta().getIdentificacion_Herramienta());
         System.out.println("El nombre del empleado es:"+objempleado1.getNombre());
         System.out.println("El apellido del empleado es:"+objempleado1.getApellido());
         System.out.println("La identificacion del empleado es:"+objempleado1.getIdentificacion());
        
    }
    
}
