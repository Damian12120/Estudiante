
package Logica_cliente;
import Logica_negocio.Estudiante;
import Logica_negocio.Materia;
import java.util.Scanner;

public class Main {

    
    public static void main(String[] args) {
      Scanner Sc=new Scanner(System.in);
      
    //llamar los elementos materia
    String nombre;
    double notafinal;
    //llamar los elementos estudiante
    String nombre_Estudiante;
    String apellido;
    String identificacion;
    
    //Preguntamos al usuario
        System.out.println("ingrese el nombre de la materia");
        nombre =Sc.nextLine();
        System.out.println("ingrese la nota final");
        notafinal =Sc.nextDouble();
        Sc.nextLine();
        
        Materia objmateria= new Materia(nombre, notafinal);

        System.out.println("ingrese el nombre del estudiante");
        nombre_Estudiante=Sc.nextLine();
        Sc.nextLine();
        System.out.println("ingrese el apellido del estudiante");
        apellido = Sc.nextLine();
        System.out.println("ingrese la identificacion");
        identificacion=Sc.nextLine();  
        Sc.nextLine();
        
        //llamamos a los objetos materia ,estudiante
          Estudiante  objEstudiante= new Estudiante(nombre_Estudiante, apellido, identificacion, objmateria);
     
     
     //mostrar en pantalla 
        System.out.println("El nombre de la materia es: "+objEstudiante.getObjmateria().getNombre());
        System.out.println("La nota final  es: "+objEstudiante.getObjmateria().getNotafinal());
        System.out.println("El nombre de estudiante es: "+objEstudiante.getNombre_Estudiante());
        System.out.println("El apellido del estudiante es: "+objEstudiante.getApellido());
        System.out.println("La identificacion es: "+objEstudiante.getIdentificacion());
             
       
     
             
        
        
    
    
    }
    
}
