import java.util.Scanner;
class MainSuma{
public static void main(String []args){
Scanner sca=new Scanner(System.in);
System.out.println("Ingresa un numero: ");
int n1 = sca.nextInt();
System.out.println("Ingresa un numero: ");
int n2 = sca.nextInt();

Suma sum =new Suma (n1, n2);
int z = sum.n1 + sum.n2;
System.out.println("Resultado: "+z);
}
}
