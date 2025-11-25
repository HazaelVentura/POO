import java.util.Scanner;
class MainLibro{
public static void main (String[] args){
Scanner sca = new Scanner (System.in);
String titulo;
String autor;
int paginas;
System.out.println("Da el titulo del libro: ");
titulo=sca.nextLine();
System.out.println("Da el autor  del libro: ");
autor=sca.nextLine();
System.out.println("Da el numero de paginas del libro: ");
paginas=sca.nextInt();

Libro l1 = new Libro( titulo, autor, paginas);
	System.out.println("El titulo es: "+l1.titulo+" El autor es: "+l1.autor+" El numero de paginas es: "+l1.paginas);
}
}
