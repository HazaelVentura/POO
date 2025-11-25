import java.util.Scanner;
class Ciclos{
public static void main(String [] args){
Scanner sca = new Scanner(System.in);
int fin;
System.out.println("Hasta que numero deseas iterar?");
fin = sca.nextInt();
for (int i=0; i<=fin; i++){
System.out.println(i);
}
}
}
