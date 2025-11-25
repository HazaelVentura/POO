import java.util.Scanner;
class MainProducto{
public static void main(String []args){
Scanner sca =new Scanner (System.in);

System.out.println("Dame el id: ");
int id = sca.nextInt();
sca.nextLine();

System.out.println("Dame el nombre: ");
String nombre = sca.nextLine();

System.out.println("Dame el cantidad: ");
int cantidad = sca.nextInt();
sca.nextLine();

System.out.println("Dame el Costo: ");
double costo = sca.nextDouble();

Producto p1 = new Producto();
p1.setId(id);
p1.setNombre(nombre);
p1.setCantidad(cantidad);
p1.setCosto(costo);

System.out.println("ID: "+p1.getId()+"Nombre: "+p1.getNombre()+"Cantidad: " +p1.getCantidad()+"Costo: "+p1.getCosto());

}
}
