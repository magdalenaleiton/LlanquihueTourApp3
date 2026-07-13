package model;

public class Guia implements Registrable {

    private String nombre;
    private Tour tour;

    public Guia(String nombre, Tour tour) {
        this.nombre = nombre;
        this.tour = tour;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Tour getTour() {
        return tour;
    }

    public void setTour(Tour tour) {
        this.tour = tour;
    }

    @Override
    public String toString() {
        return "Guia{" +
                "nombre='" + nombre + '\'' +
                ", tour=" + tour.getNombre() +
                '}';
    }
    @Override
public String mostrarResumen() {
    return "Guia: " + nombre + " | Tour: " + tour.getNombre();
}
}
