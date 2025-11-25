import java.util.Scanner;
class Prom{
public static void main(String[] args){
Scanner sca = new Scanner (System.in);
int n1, n2 ,n3, n4, n5, promedio;
System.out.println("Ingresa un numero: ");
n1 = sca.nextInt();
System.out.println("Ingresa un numero: ");
n2 = sca.nextInt();
System.out.println("Ingresa un numero: ");
n3 = sca.nextInt();
System.out.println("Ingresa un numero: ");
n4 = sca.nextInt();
System.out.println("Ingresa un numero: ");
n5 = sca.nextInt();
promedio = (n1 + n2 + n3 + n4 + n5) / 5;
System.out.println(promedio);
}
}
