import java.util.Scanner;
class Nombre{
public static void main(String [] args){
Scanner sca = new Scanner (System.in);
String name;
int edad;
System.out.println ("Cual es tu nombre?");
name = sca.nextLine();
System.out.println ("Cual es tu edad?");
edad = sca.nextInt();
System.out.println("Mi nombre es:  "+name+ " y su edad es:  "+edad);

}
}
