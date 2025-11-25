import java.util.Scanner;
class Main{
public static void main (String [] args){
Scanner sca = new Scanner (System.in);
boolean salir = true;
do{
try{
    System.out.println ("  || MENU DE OPCIONES ||");
    System.out.println ("1 - Suma");
    System.out.println ("2 - Resta");
    System.out.println ("3 - Multiplicacion");
    System.out.println ("4 - Division");
    System.out.println ("5 - Numeracion");
    System.out.println ("6 - Verificar edad");
    System.out.println ("7 - Palabra letra x letra");
    System.out.println ("0 - Salir");
    System.out.println ("===========================");
    System.out.println ("Elige una opcion: ");
    int opt = sca.nextInt();
    sca.nextLine();
        switch (opt){
            case 0:
                System.out.println("Saliendo...\n");
                salir=false;
                break;

            case 1:{
                System.out.println("** SUMA **\n");
                	System.out.println("Ingresa un numero:");
	                double a = sca.nextDouble();
	                System.out.println("Ingresa otro numero:");
	                double b = sca.nextDouble();
                    System.out.println ("La suma es:" + Suma(a, b)+"\n");
                break;
            }
            case 2:{
                System.out.println("** RESTA **\n");
                    System.out.println("Ingresa un numero:");
	                double a = sca.nextDouble();
	                System.out.println("Ingresa otro numero:");
	                double b = sca.nextDouble();
                    System.out.println ("La resta es:" + Resta(a, b)+"\n");
                break;
            }
            case 3:{
                System.out.println("** MULTIPLICACION **\n");
                    System.out.println("Ingresa un numero:");
	                double a = sca.nextDouble();
	                System.out.println("Ingresa otro numero:");
	                double b = sca.nextDouble();
                    System.out.println ("La multiplicacion es:" + Multiplicacionn(a, b)+"\n");
                break;
            }
            case 4:{
                System.out.println("** DIVISION **\n");
                    System.out.println("Ingresa un numero:");
	                double a = sca.nextDouble();
	                System.out.println("Ingresa otro numero:");
	                double b = sca.nextDouble();
                    System.out.println ("La division es:" + Multiplicacionn(a, b)+"\n");
                break;
            }
            case 5:
                System.out.println("** NUMERACION  **\n");
                    System.out.print("Ingresa el número inicial: ");
                    int inicio = sca.nextInt();
                    System.out.print("Ingresa el número final: ");
                    int fin = sca.nextInt();
                    sca.nextLine();
                    System.out.println(Numeracion(inicio, fin)+"\n");
                break;

            case 6:
                System.out.println("** VERIFICACION DE EDAD **\n");
                    System.out.print("Ingresa tu edad: ");
                    int edad = sca.nextInt();
                    sca.nextLine();
                    System.out.println(VerificarEdad(edad)+"\n");
                break;

            case 7:
                System.out.println("** PALABRA LETRA X LETRA **\n");
                    System.out.print("Ingresa una palabra: ");
                    String palabra = sca.nextLine();
                    System.out.println(PalabraLetra(palabra)+"\n");
                break;

            default:
                System.out.println("|| Error: Ingresa un numero valido ||\n");
                break;
            }
        }catch(Exception e){
            System.out.println("|| Error: Ingrese un numero valido / o por lo contrario una palabra valida (presione enter para continuar). ||\n");
            sca.nextLine();
        }
    }while (salir);
    }
    public static double Suma (double a, double b){ //case 1
        return a + b;
    }
    public static double Resta (double a, double b){ //case 2
        return a - b;
    }
    public static double Multiplicacionn (double a, double b){ //case 3
        return a * b;
    }
    public static double Division (double a, double b){ //case 4
        return a / b;
    }
    public static String Numeracion(int inicio, int fin){ //case 5
        String resultado = "Secuencia: ";
        if (inicio <= fin){
            for (int i = inicio; i <= fin; i++) {
                resultado += i + " ";
            }
        } else {
            for (int i = inicio; i >= fin; i--) {
                resultado += i + " ";
            }
        }
        return resultado;
        }
    public static String VerificarEdad(int edad){ //case 6
        if(edad < 0){
            return "Edad inválida.";
        }
        if(edad < 18){
            return "Eres menor de edad.";
        }
        else{
            return "Eres mayor de edad.";
        }
    }
    public static String PalabraLetra(String palabra){ //case 7
        String resultado = "Letras:\n";
        for (int i = 0; i < palabra.length(); i++) {
            resultado += palabra.charAt(i) + "\n";
        }
        return resultado;
    }
}

