import java.util.Scanner;
class ServiceProducto{
public static void Datos(){
Scanner sca = new Scanner(System.in);
int i = 0;
do{
System.out.println("Ingresa el id del Producto: ");
int id = sca.nextInt();
sca.nextLine();

System.out.println("Ingresa el nombre del producto: ");
String nombre = sca.nextLine();

System.out.println("Ingresa el costo del producto: ");
double costo = sca.nextDouble();

Producto e1 = new Producto();
e1.setId(id);
e1.setNombre(nombre);
e1.setCosto(costo);

System.out.println("El id del producto es: " +e1.getId()+ "\nEl nombre del producto es: " +e1.getNombre()+ "\nEl costo del producto es: "+e1.getCosto()+"\n");
i++;
}
while (i<=1);

}
}
