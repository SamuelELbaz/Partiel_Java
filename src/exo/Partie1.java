package exo;

import models.Trip;

import java.util.List;
import java.util.function.Predicate;
import java.time.LocalDate;

public class Partie1 {

    Predicate<Trip> isLongAndExpensive = trip -> trip.distanceKm() > 10 && trip.price() > 20;
    Predicate<Trip> isBad = trip -> trip.rating() < 3;
    Predicate<Trip> isRecent = trip -> trip.startTime().toLocalDate().isAfter(LocalDate.now().minusDays(2));

    public List<Trip> longAndExpensiveTrips(List<Trip> trips) {
        // distance > 10km et prix > 20€
        return trips.stream()
                .filter(isLongAndExpensive)
                .toList();
    }

    public List<Trip> badTrips(List<Trip> trips) {
        // rating < 3
        return trips.stream()
                .filter(isBad)
                .toList();
    }

    public List<Trip> recentTrips(List<Trip> trips) {
        // aujourd’hui ou hier
        return trips.stream()
                .filter(isRecent)
                .toList();
    }
}
