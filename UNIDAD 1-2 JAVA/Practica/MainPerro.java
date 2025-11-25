import java.util.Scanner;

class MainPerro{
public static void main(String []args){
Scanner sca = new Scanner (System.in);
int i=0;
do{
int edad;
String raza, nombre;
System.out.println("Dame la edad: ");
edad = sca.nextInt();
sca.nextLine();
System.out.println("Dame la raza:");
raza = sca.nextLine();
System.out.println("Dame el nombre: ");
nombre = sca.nextLine();
	Perro p1= new Perro(edad, raza, nombre);
System.out.println( " edad: "+p1.edad+" raza: "+p1.raza+" nombre: "+p1.nombre);
 i++;
}
while (i<3);
}
}

