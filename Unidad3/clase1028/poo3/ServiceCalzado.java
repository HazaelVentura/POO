import java.util.Scanner;
class ServiceCalzado{
public static void main(String[]args){
Scanner sca=new Scanner(System.in);

System.out.println("Dame el id");
int id=sca.nextInt();

System.out.println("Dame el nombre");
String nombre=sca.nextString();

System.out.println("Dmale la marca");
String marca=sca.nextString();
Calzado c1=new Calzado();

c1.setId(int id);
c1.setNombre(String nombre);
c1.setMarca(String marca);

System.out.prinln("Id:"+c1.getId()+"Nombre:"+c1.getNombre()+"Marca:"+c1.getMarca();
}
}

