package business;

import business.tools.enums.Location;
import business.tools.enums.Tariff;
import business.tools.interfaces.Showable;
import data.SQLite;

import java.sql.SQLException;
import java.util.*;


@SuppressWarnings("FieldCanBeLocal")
public class VauxHall implements Showable {
    private final SQLite db = new SQLite();
    private static VauxHall instance;
    public String name;
    public ArrayList<Passenger> passengers;

    public int totalTickets;
    public int ticketsLeft;

    private VauxHall() {
        this.name = "Moskovsky Railway Terminal, 1 passenger one ticket ONLY!!!";
        this.ticketsLeft = (new Random()).nextInt(23) + 1;
        this.passengers = new ArrayList<>();
        this.totalTickets = 100;
        for (int i = 0; i < totalTickets - ticketsLeft; i++) {
            this.passengers.add(Passenger.createRand());
        }
    }

    public void restore() {
        try {
            db.selectVauxHall(this);
            db.selectPassengers(this);
        } catch (SQLException e) {
            System.out.println("Некорректные данные для восстановления");
            System.exit(-1);
        }
    }

    public void store() {
        try {
            db.createVauxHall();
            db.createPassenger();
            db.insertVauxHall(this);
            db.insertPassengers(this);
            db.commit();
        } catch (SQLException e) {
            System.out.println("Некорректные данные для сохранения");
            System.exit(-1);
        }
    }

    public List<Passenger> getPassengers() {
        Collections.sort(this.passengers);
        return this.passengers;
    }

    public static VauxHall getInstance() {
        if (instance == null) {
            instance = new VauxHall();
        }
        return instance;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();

        s.append(String.format("\nName: %s\n", this.name));
        s.append(String.format("\nTickets left: %s\n", this.ticketsLeft));

        s.append("\nDestinations: \n");
        for (Location l : Location.values()) {
            s.append(String.format("%s | ", l));
        }

        s.append("\n\nTariffs:\n");
        for (Tariff t : Tariff.values()) {
            s.append(String.format("%s | ", t));
        }

        s.append("\n\n");

        return s.toString();
    }

    public void printPassengers() {
        System.out.println("\nPassengersList: ");
        for (Passenger p : passengers) {
            System.out.printf("%s |\n ", p.toString());
        }
    }
}
