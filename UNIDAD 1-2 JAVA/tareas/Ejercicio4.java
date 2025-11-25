import java.util.Scanner;
class Ejercicio4{
public static void main(String [] args){
Scanner sca = new Scanner(System.in);
String name;
int age;
String fruit;
System.out.println("Cual es tu nombre?");
name = sca.nextLine();
System.out.println("Cuantos años tienes");
age = sca.nextInt();
sca.nextLine();
System.out.println("Cual es tu fruta favorita");
fruit = sca.nextLine();
System.out.println("Hola, mi nombre es "+name+", tengo" +age+" años y mi fruta favorita es "+fruit);
}
}
