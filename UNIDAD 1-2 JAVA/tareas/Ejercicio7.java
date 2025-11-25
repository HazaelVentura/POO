import java.util.Scanner;
class Ejercicio7{
public static void main (String [] args){
Scanner sca = new Scanner(System.in);
double n1, n2, n3, prom;
System.out.println("Dame la primera calificacion: ");
n1 = sca.nextDouble();

System.out.println("Dame la segunda calificacion: ");
n2 = sca.nextDouble();

System.out.println("Dame la tercera calificacion :");
n3 = sca.nextDouble();

prom = (n1 + n2 + n3) / 3;
System.out.println("El promedio es: "+prom);
}
}
