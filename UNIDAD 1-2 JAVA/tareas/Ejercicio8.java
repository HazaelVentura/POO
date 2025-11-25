import java.util.Scanner;
class Ejercicio8{
public static void main(String [] args){
Scanner sca = new Scanner (System.in);
int n1;
int n2;
System.out.println("Ingresa un numero entero:");
n1 = sca.nextInt();
System.out.println("Ingresa otro numero entero:");
n2 = sca.nextInt();
if (n1>n2){
   System.out.println("el numero "+n1+" es el mayor");
   }
else{
     System.out.println("el numero "+n2+" es el mayor");
}
}
}
