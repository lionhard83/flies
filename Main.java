import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        Airport cta = new Airport("Fontanarossa", "Catania", "CTA");
        Airport mls = new Airport("Silvio Berlusconi", "Varese", "MPX");
        Airport fco = new Airport("Leonardo da Vinci", "Roma", "FCO");
        Airport nap = new Airport("Capodichino", "Napoli", "NAP");

        Airline a = new Airline("Boing 747", 300);
        Airline a2 = new Airline("Boing 737", 250);
        Cargo c = new Cargo("MD11", 300);

        cta.addFly(cta.getIata(), mls.getIata(), LocalDateTime.of(2026, 05, 20, 10, 10), null, a);
        cta.addFly(cta.getIata(), fco.getIata(), LocalDateTime.of(2026, 06, 20, 10, 10), null, a2);
        cta.addFly(cta.getIata(), nap.getIata(), LocalDateTime.of(2026, 07, 20, 11, 20), null, c);

        System.out.println(cta.printFly());
    }
}
