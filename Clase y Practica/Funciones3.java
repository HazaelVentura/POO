import java.util.Scanner;

class Funciones3{
      public static void main (String[]args){
        Scanner sca = new Scanner (System.in);
do{
	System.out.println("Que operacion deseas hacer");
	System.out.println("1. Suma");
	System.out.println("2. Resta");
	System.out.println("3. Salir");
	int opt = sca.nextInt ();
	if  (opt==3){
	System.out.println("Saliendo");
	break;
	}

	if (opt==1){
	System.out.println("Ingresa un numero:");
	int a = sca.nextInt();
	System.out.println("Ingresa otro numero:");
	int b = sca.nextInt();
	int rs = Suma (a, b);
        System.out.println ("La suma es:" + rs);
	}

	if (opt==2){
	System.out.println("Ingresa un numero:");
	int a = sca.nextInt();
	System.out.println("Ingresa un numero:");
	int b = sca.nextInt();
	int rr = Resta (a, b);
        System.out.println ("La resta es:" + rr);
        }
}
while (true);
}
public static int Suma (int n1, int n2){
	return n1 + n2;
}
public static int Resta (int n1, int n2){
        return n1 - n2;
}
}
