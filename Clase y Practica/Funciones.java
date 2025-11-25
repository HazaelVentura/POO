import java.util.Scanner;
class Funciones {
	public static void main (String[] args){
		Scanner o = new Scanner (System.in);

		System.out.println("Ingresa un numero: ");
		int a = o.nextInt();

		System.out.println("Ingresa un numero: ");
		int b = o.nextInt();

		int rs = Suma (a, b);
		System.out.println ("La suma es:" + rs);
}

public static int Suma (int n1,int n2){
	return n1 + n2;
}
public static int Resta (int n1, int n2){
	return n1 - n2;
}
public static int Multiplicacion (int n1, int n2){
	return n1 * n2;
}
public static double  Div (int n1, int n2){
        return n1 / n2;
}
}
