import factory.TripFactory;
import models.Trip;
import exo.Partie1;
import exo.Partie2;
import exo.Partie3;
import exo.Partie4;

void main() {
    List<Trip> trips = TripFactory.generateTrips(10);
    List<Trip> lotsOfTrips = TripFactory.generateTrips(10000000);

    Partie1 partie1 = new Partie1();

    System.out.println("Ex 1 : longAndExpensiveTrips");
    partie1.longAndExpensiveTrips(trips).forEach(System.out::println);

    System.out.println("\nEx 2 : badTrips");
    partie1.badTrips(trips).forEach(System.out::println);

    System.out.println("\nEx 3 : recentTrips");
    partie1.recentTrips(trips).forEach(System.out::println);

    Partie2 partie2 = new Partie2();

    System.out.println("\nEx 4 : countByCity");
    partie2.countByCity(trips).forEach((city, count) ->
            System.out.println(city + " : " + count));

    System.out.println("\nEx 5 : revenueByDriver");
    partie2.revenueByDriver(trips).forEach((driver, revenue) ->
            System.out.println(driver + " : " + revenue));

    System.out.println("\nEx 6 : avgDurationByCity");
    partie2.avgDurationByCity(trips).forEach((city, avg) ->
            System.out.println(city + " : " + avg));

    Partie3 partie3 = new Partie3();

    System.out.println("\nEx 7 : top10ExpensiveTrips");
    partie3.top10ExpensiveTrips(trips).forEach(t ->
            System.out.println(t.id() + " | price: " + t.price()));

    System.out.println("\nEx 8 : bestTrip");
    partie3.bestTrip(trips).ifPresent(t ->
            System.out.println(t.id() + " | rating: " + t.rating()));

    Partie4 partie4 = new Partie4();

    System.out.println("\nEx 10 : totalRevenueSequential");
    System.out.println("Total : " + partie4.totalRevenueSequential(trips));

    System.out.println("\nEx 11 : totalRevenueParallel");
    System.out.println("Total : " + partie4.totalRevenueParallel(trips));

    System.out.println("\nEx 12 : countByCityParallel");
    partie4.countByCityParallel(trips).forEach((city, count) ->
            System.out.println(city + " : " + count));

    System.out.println("\nEx 13 : premiumTripsParallel");
    partie4.premiumTripsParallel(trips).forEach(t ->
            System.out.println(t.id() + " | price: " + t.price() + " | rating: " + t.rating()));
    // appeler les méthodes des exos ici
    // pour tester si ça marche bien, générer une liste de 10 éléments et afficher le résultat
}