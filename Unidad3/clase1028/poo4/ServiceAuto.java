import java.util.Scanner;
class ServiceAuto{
public static void Datos(){
Scanner sca = new Scanner (System.in);
int i = 0;
do{
System.out.println("Dame el id del auto: ");
int id = sca.nextInt();
sca.nextLine();
System.out.println("Dame la marca del auto: ");
String marca = sca.nextLine();
System.out.println("Dame el nombre del auto: ");
String nombre = sca.nextLine();

Auto a1 = new Auto();
a1.setId(id);
a1.setMarca(marca);
a1.setNombre(nombre);

System.out.println("\nEl id del auto es: "+a1.getId()+"\nLa marca del auto es: "+a1.getMarca()+"\nEl nombre del auto es: "+a1.getNombre());
i++;
}while(i<2);
}
}
