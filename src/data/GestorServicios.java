package data;

import model.RutaGastronomica;
import model.PaseoLacustre;
import model.ExcursionCultural;

public class GestorServicios {

    public void mostrarServicios() {

        RutaGastronomica ruta1 =
                new RutaGastronomica("Sabores del Sur", 4, 5);

        RutaGastronomica ruta2 =
                new RutaGastronomica("Ruta de la Cerveza", 3, 4);

        PaseoLacustre paseo1 =
                new PaseoLacustre("Lago Llanquihue", 2, "Catamaran");

        PaseoLacustre paseo2 =
                new PaseoLacustre("Baia de Puerto Varas", 1, "Lancha");

        ExcursionCultural excursion1 =
                new ExcursionCultural("Museos de Frutillar", 5, "Teatro del Lago");

        ExcursionCultural excursion2 =
                new ExcursionCultural("Patrimonio Aleman", 4, "Casa Kuschel");

        System.out.println(ruta1);
        System.out.println(ruta2);

        System.out.println(paseo1);
        System.out.println(paseo2);

        System.out.println(excursion1);
        System.out.println(excursion2);
    }
}