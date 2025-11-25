class Estacionamiento{
private int capacidad;
private double CostoxHora;
private String nombre;
private String ubicacion;
private String horario;

public int getCapacidad() {
    return capacidad;
}
public void setCapacidad(int capacidad) {
    this.capacidad = capacidad;
}
public double getCostoxHora() {
    return CostoxHora;
}
public void setCostoxHora(double costoxHora) {
    CostoxHora = costoxHora;
}
public String getNombre() {
    return nombre;
}
public void setNombre(String nombre) {
    this.nombre = nombre;
}
public String getUbicacion() {
    return ubicacion;
}
public void setUbicacion(String ubicacion) {
    this.ubicacion = ubicacion;
}
public String getHorario() {
    return horario;
}
public void setHorario(String horario) {
    this.horario = horario;
}
}