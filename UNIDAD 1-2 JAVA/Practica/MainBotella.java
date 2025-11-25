import java.util.Scanner;
class MainBotella{
public static void main(String[] args){
Scanner sca=new Scanner (System.in);
String respuesta;
do{
String material, marca;
int ml;

System.out.println("De que material es la botella");
material=sca.nextLine();

System.out.println("Que marca es la botella");
marca=sca.nextLine();

System.out.println("Que capacidad (ml) es la botella");
ml=sca.nextInt();
sca.nextLine();

Botella b1=new Botella (material, marca, ml);

System.out.println("La botella es de "+b1.material+", Es de la marca "+b1.marca+" y tiene una capacidad de "+b1.ml+"ml");

System.out.println("Quiere registrar otra botella?(si o no): ");
        respuesta = sca.nextLine();
}
while (respuesta.equalsIgnoreCase("si"));

}
}
