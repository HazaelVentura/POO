import java.util.Scanner;
class Ejercicio15{
public static void main(String[] args){
Scanner sca = new Scanner(System.in);
int n1, n2, n3;
System.out.println("Ingresa un numero: ");
n1 = sca.nextInt();
System.out.println("Ingresa un numero: ");
n2 = sca.nextInt();
System.out.println("Ingresa un numero: ");
n3 = sca.nextInt();
int mayor = n1;
	if (n2>mayor){
	mayor=n2;
	}
	if (n3>mayor){
	mayor=n3;
	}
	System.out.println("El mayor es: "+mayor);
}
}
