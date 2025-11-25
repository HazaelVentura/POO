import java.util.Scanner;
class MainEmpleado{
public static void main(String[]args){
Scanner sca=new Scanner (System.in);
String nombre, puesto;
int salario;
System.out.println("ingresa tu nombre");
nombre=sca.nextLine();
System.out.println("ingresa tu puesto");
puesto=sca.nextLine();
System.out.println("ingresa tu salario");
salario=sca.nextInt();

Empleado e1=new Empleado(nombre, puesto, salario);

System.out.println("Tu nombre es: "+e1.nombre+" Tu puesto es: "+e1.puesto+" Tu salario es: "+e1.salario);

}
}
