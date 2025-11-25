import java.util.Scanner;
class Ejercicio1{
public static void main(String [] args){
Scanner sca = new Scanner(System.in);
String name;
String carreer;
System.out.println ("Cual es tu nombre?");
name = sca.nextLine();
System.out.println ("Que carrera estas estudiando");
carreer = sca.nextLine();
System.out.println ("Hola, mi nombre es " +name+ " y estudio " +carreer);
}
}
