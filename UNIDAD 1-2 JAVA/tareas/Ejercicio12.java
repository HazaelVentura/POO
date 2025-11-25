import java.util.Scanner;
class Ejercicio12{
public static void main(String[] args){
Scanner sca = new Scanner (System.in);
int n;
System.out.println("Ingresa un numero entero: ");
n = sca.nextInt();
for (int i = 1; i<=n; i++){
	if(i%2==1){
	System.out.println(i);
}
}
}
}
