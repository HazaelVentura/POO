import java.util.Scanner;
class Ejercicio9{
public static void main (String [] args){
Scanner sca = new Scanner (System.in);
double  base, altura, area; 
System.out.println("Ingresa la base del rectangulo: ");
base = sca.nextDouble();
System.out.println("Ingresa la altura del rectangulo: ");
altura = sca.nextDouble();
area = base * altura;
System.out.println(area);
}
}
