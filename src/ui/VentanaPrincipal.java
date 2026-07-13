package ui;

import data.GestorEntidades;
import javax.swing.JOptionPane;
import model.ColaboradorExterno;
import model.Guia;
import model.Tour;
import model.Vehiculo;

public class VentanaPrincipal {

    private GestorEntidades gestor;

    public VentanaPrincipal() {
        gestor = new GestorEntidades();
    }

    public void iniciar() {

        int opcion;

        do {

            String entrada = JOptionPane.showInputDialog(
        "=== LLANQUIHUE TOUR ===\n\n"
        + "1. Agregar Guía\n"
        + "2. Agregar Vehículo\n"
        + "3. Agregar Colaborador\n"
        + "4. Mostrar Entidades\n"
        + "5. Salir");

if (entrada == null || entrada.trim().isEmpty()) {
    break; // Si presiona Cancelar o cierra la ventana, termina el programa
}

opcion = Integer.parseInt(entrada);

            switch (opcion) {

                case 1:

                    String nombre = JOptionPane.showInputDialog("Nombre del guía");

                    Tour tour = new Tour("Tour de ejemplo", "Aventura", 25000);

                    Guia guia = new Guia(nombre, tour);

                    gestor.agregarEntidad(guia);

                    break;

                case 2:

                    String patente = JOptionPane.showInputDialog("Patente");

                    String marca = JOptionPane.showInputDialog("Marca");

                    int capacidad = Integer.parseInt(
                            JOptionPane.showInputDialog("Capacidad"));

                    Vehiculo vehiculo = new Vehiculo(patente, marca, capacidad);

                    gestor.agregarEntidad(vehiculo);

                    break;

                case 3:

                    String nombreCol = JOptionPane.showInputDialog("Nombre");

                    String especialidad = JOptionPane.showInputDialog("Especialidad");

                    ColaboradorExterno colaborador =
                            new ColaboradorExterno(nombreCol, especialidad);

                    gestor.agregarEntidad(colaborador);

                    break;

                case 4:

                    JOptionPane.showMessageDialog(null,
                    gestor.mostrarEntidades());

                    break;

            }

        } while (opcion != 5);

    }

}