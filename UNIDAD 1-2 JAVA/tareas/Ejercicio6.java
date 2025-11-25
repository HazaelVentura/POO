import java.util.Scanner;
class Ejercicio6{
public static void main(String [] args){
Scanner sca = new Scanner(System.in);
String name;
int age;
String career;
String city;
System.out.println("Cual es tu nombre?");
name = sca.nextLine();
System.out.println("Cuantos años tienes?");
age = sca.nextInt();
sca.nextLine();
System.out.println("Que carrera estudias?");
career = sca.nextLine();
System.out.println("Cual es tu ciudad de origen?");
city = sca.nextLine();
System.out.println("Hola, me llamo "+name+", tengo "+age+", estudio "+career+" y soy de "+city);
}
}
