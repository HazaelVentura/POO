import java.util.Scanner;
class Edad{
public static void main(String[] args){
Scanner sca = new Scanner (System.in);
int n;
System.out.println("Ingresa tu edad: ");
n = sca.nextInt();
if (n<18){
System.out.println("Tienes "+n+" eres menor de edad.");
}
else {
System.out.println("Tienes "+n+" eres mayor de edad.");
}
}
}
