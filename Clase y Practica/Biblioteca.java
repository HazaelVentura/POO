class Biblioteca{
private String nombre;
private String direccion;
private int numLibros;
private String horario;
private double precioEntrada;

public String getNombre(){
	return nombre;
}
public String getDireccion(){
	return direccion;
}
public int getNumLibros(){
	return numLibros;
}
public String getHorario(){
	return horario;
}
public double getPrecioEntrada(){
	return precioEntrada;
}
public void setNombre(String nombre){
	this.nombre=nombre;
}
public void setDireccion(String direccion){
	this.direccion=direccion;
}
public void setNumLibros(int numLibros){
	this.numLibros=numLibros;
}
public void setHorario(String horario){
	this.horario=horario;
}
public void setPrecioEntrada(double precioEntrada){
	this.precioEntrada=precioEntrada;
}
}
