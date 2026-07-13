package service;

import java.util.ArrayList;
import model.Tour;

public class TourService {

    public void mostrarToursCaros(ArrayList<Tour> tours) {

        for (Tour tour : tours) {

            if (tour.getPrecio() > 25000) {

                System.out.println(tour);
            }
        }
    }
}