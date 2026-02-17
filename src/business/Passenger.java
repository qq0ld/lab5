package business;

import business.tools.Check;
import business.tools.interfaces.Showable;

import java.util.*;


@SuppressWarnings({"unused", "FieldCanBeLocal", "ClassCanBeRecord"})
public class Passenger implements Showable, Comparable<Passenger> {
    public final String name;
    public final String passID;
    public final Ticket ticket;
    public final String mesto;
    public final int price;
    private static final Scanner sc = new Scanner(System.in);

    public Passenger(String name, String passID, String mesto, int price, Ticket ticket) {
        this.mesto = mesto;
        this.name = name;
        this.passID = passID;
        this.price = price;
        this.ticket = ticket;
    }

    public static Passenger create() {
        Ticket ticket;
        ticket = Ticket.buy();
        Check.CheckPassID(sc);

        return new Passenger(Check.CheckName(sc), UUID.randomUUID().toString(), ticket.getMesto(), ticket.getPrice(), ticket);
    }

    public static Passenger createRand() {
        ArrayList<String> names = new ArrayList<>(Arrays.asList("Emelya", "Ilya", "Torcheslav", "KhuyanLao"));

        String name = names.get(new Random().nextInt(names.size()));
        String passId = UUID.randomUUID().toString();

        Ticket ticket = Ticket.buyRand();

        return new Passenger(name, passId, ticket.getMesto(), ticket.getPrice(), ticket);
    }

    @Override
    public String toString() {
        return String.format(
                "Пассажир {имя = '%s', ID = '%s', место = '%s', цена = '%d'}",
                name,
                passID,
                ticket.getMesto(),
                ticket.getPrice()
        );
    }

    @Override
    public int compareTo(Passenger o) {
        return this.mesto.compareTo(o.mesto);
    }
}
