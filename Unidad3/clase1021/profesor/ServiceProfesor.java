import java.util.Scanner;
class ServiceProfesor{

public static void agregarProfesor(){
Scanner sca = new Scanner (System.in);
System.out.println("||Registro de Profesores||\n");
System.out.println("Dame el id");
int id = sca.nextInt();
sca.nextLine();

System.out.println("Dame el nombre");
String nombre = sca.nextLine();

System.out.println("Dame la materia");
String materia = sca.nextLine();

Profesor p1 = new Profesor();
p1.setId(id);
p1.setNombre(nombre);
p1.setMateria(materia);

System.out.println("ID: "+p1.getId()+"\nNombre: "+p1.getNombre()+"\nMateria: " +p1.getMateria());
}
}
