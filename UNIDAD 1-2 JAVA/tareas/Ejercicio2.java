import java.util.Scanner;
class Ejercicio2{
public static void main(String [] args){
Scanner sca = new Scanner(System.in);
int number;
System.out.println ("Ingresa un numero entero:");
number = sca.nextInt();
	if (number%2==0){
	   System.out.println ("El numero " +number+ " es par");
	}
	else{
	   System.out.println("El numero " +number+ " es impar");
	}
}
}
