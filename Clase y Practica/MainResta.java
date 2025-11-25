import java.util.Scanner;
class MainResta{
public static void main(String[]args){
Scanner sca = new Scanner(System.in);
int n1, n2, n3;

System.out.println( "dame tu numero");
n1 = sca.nextInt();
sca.nextLine();
System.out.println("dame tu otro numero");
n2 = sca.nextInt();
sca.nextLine();
Resta a1 = new Resta(n1, n2);
n3 = a1.n1 - a1.n2;

System.out.println("tu resta es:" +n3);
}
} 


