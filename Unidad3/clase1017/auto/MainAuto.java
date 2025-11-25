class MainAuto{
public static void main(String[]args){

Auto a1 = new Auto();
Auto a2 = new Auto();
Auto a3 = new Auto();

a1.setId(1);
a1.setModelo("Fiesta");
a1.setColor("Rojo");
a1.setPlaca("X3F3AT");
a1.setMarca("Ford");

a2.setId(2);
a2.setModelo("Camaro");
a2.setColor("Amarillo");
a2.setPlaca("F3A6T");
a2.setMarca("Chevrolet");

a3.setId(3);
a3.setModelo("Versa");
a3.setColor("Gris");
a3.setPlaca("NON56FAT");
a3.setMarca("Nissan");

System.out.println("Id: "+a1.getId()+" || Modelo: "+a1.getModelo()+" || Color: "+a1.getColor()+" || Placa: "+a1.getPlaca()+" || Marca: "+a1.getMarca());
System.out.println("Id: "+a2.getId()+" || Modelo: "+a2.getModelo()+" || Color: "+a2.getColor()+" || Placa: "+a2.getPlaca()+" || Marca: "+a2.getMarca());
System.out.println("Id: "+a3.getId()+" || Modelo: "+a3.getModelo()+" || Color: "+a3.getColor()+" || Placa: "+a3.getPlaca()+" || Marca: "+a3.getMarca());

}
}
