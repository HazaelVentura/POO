import java.util.Scanner;
class Ejercicio11{
public static void main(String[] args){
Scanner sca = new Scanner (System.in);
int n;
System.out.println("Ingresa un numero entero: ");
n = sca.nextInt();
for (int i=0; i<=n; i++){
	if (i%2==0){
	System.out.println(i);
}
}
}
}
