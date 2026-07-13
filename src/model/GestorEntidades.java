package data;

import java.util.ArrayList;
import model.ColaboradorExterno;
import model.Guia;
import model.Registrable;
import model.Vehiculo;

public class GestorEntidades {

    private ArrayList<Registrable> entidades;

    public GestorEntidades() {
        entidades = new ArrayList<>();
    }

    public void agregarEntidad(Registrable entidad) {
        entidades.add(entidad);
    }

   public String mostrarEntidades() {

    StringBuilder resultado = new StringBuilder();

    for (Registrable entidad : entidades) {

        resultado.append(entidad.mostrarResumen()).append("\n");

        if (entidad instanceof Guia) {
            resultado.append("Tipo: Guía Turístico\n\n");

        } else if (entidad instanceof Vehiculo) {
            resultado.append("Tipo: Vehículo\n\n");

        } else if (entidad instanceof ColaboradorExterno) {
            resultado.append("Tipo: Colaborador Externo\n\n");
        }
    }

    return resultado.toString();
}
   }
