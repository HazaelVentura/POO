import java.util.Scanner;
class Funciones2 {
        public static void main (String[] args){
                Scanner o = new Scanner (System.in);

                System.out.println("Ingresa un numero: ");
                int a = o.nextInt();

                System.out.println("Ingresa un numero: ");
                int b = o.nextInt();

                System.out.println("Ingresa un numero: ");
                int c = o.nextInt();

                int rs = Suma (a, b, c);
                System.out.println ("La suma es:" + rs);

		int rr = Resta (a, b, c);
                System.out.println ("La resta es:" + rr);

}
public static int Suma (int n1, int n2, int n3){
        return n1 + n2 + n3;
}
public static int Resta (int n1, int n2, int n3){
        return n1 - n2 - n3;
}
}
