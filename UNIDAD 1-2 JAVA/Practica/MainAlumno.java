import java.util.Scanner;
class MainAlumno{
public static void main(String[]args){
Scanner sca=new Scanner (System.in);
int i=0;
do{
int id;
String nombre, carrera;
System.out.println("Ingresa tu id: ");
id=sca.nextInt();
sca.nextLine();
System.out.println("Ingresa tu  nombre: ");
nombre=sca.nextLine();
System.out.println("Ingresa tu carrera: ");
carrera=sca.nextLine();
Alumno a1=new Alumno(id, nombre, carrera);
Alumno a2=new Alumno(2345, "hazael", "ingenieria");
System.out.println("El id es: "+a1.id+" tu nombre es: "+a1.nombre+" tu carrera es:"+a1.carrera);
System.out.println("El id es: "+a2.id+" tu nombre es: "+a2.nombre+" tu carrera es:"+a2.carrera);
i++;
}
while (i<3);

}
}
