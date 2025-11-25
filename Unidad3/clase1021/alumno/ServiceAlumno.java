import java.util.Scanner;
class ServiceAlumno{
public static void main (String []args){
System.out.println ("Registro de alumno");
agregarAlumno ();
}
public static void agregarAlumno(){
Scanner sca = new Scanner (System.in);
System.out.println("Dame el id");
int id = sca.nextInt();
sca.nextLine();

System.out.println("Dame el nombre");
String nombre = sca.nextLine();

System.out.println("Dame la carrera");
String carrera = sca.nextLine();

System.out.println("ID: "+id+" Nombre: "+nombre+" Carrera: " +carrera);
}
}
