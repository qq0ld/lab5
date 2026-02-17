package data;

import business.Passenger;
import business.Ticket;
import business.VauxHall;

import java.sql.*;
import java.util.ArrayList;

@SuppressWarnings("SqlSourceToSinkFlow")
public class SQLite {
    private final Connection connection;

    public SQLite() {
        String url = "jdbc:sqlite:backup.db";
        try {
            this.connection = DriverManager.getConnection(url);
            this.connection.setAutoCommit(false);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void createVauxHall() throws SQLException {
        String sql = """
                CREATE TABLE IF NOT EXISTS vaux_hall (
                    id INTEGER PRIMARY KEY,
                    name TEXT,
                    ticketsLeft INTEGER
                );
                """;

        Statement stmt = connection.createStatement();
        stmt.execute(sql);
        this.clearTable("vaux_hall");
    }

    public void insertVauxHall(VauxHall vh) throws SQLException {
        String sql = """
                INSERT INTO vaux_hall (name, ticketsLeft)
                VALUES(?, ?)
                """;
        PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        stmt.setString(1, vh.name);
        stmt.setInt(2, vh.ticketsLeft);
        stmt.executeUpdate();
    }

    public void selectVauxHall(VauxHall vh) throws SQLException {
        String sql = """
                SELECT name, ticketsLeft FROM vaux_hall WHERE id = ?
                """;
        PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        stmt.setInt(1, 1);
        ResultSet rs = stmt.executeQuery();
        rs.next();
        vh.name = rs.getString("name");
        vh.ticketsLeft = rs.getInt("ticketsLeft");
    }

    public void createPassenger() throws SQLException {
        String sql = """
                CREATE TABLE IF NOT EXISTS passenger (
                    id INTEGER PRIMARY KEY,
                    name TEXT,
                    passID TEXT,
                    mesto TEXT,
                    price INTEGER,
                    tariff TEXT
                );
                """;
        Statement stmt = connection.createStatement();
        stmt.execute(sql);
        this.clearTable("passenger");
    }

    public void insertPassengers(VauxHall vh) throws SQLException {
        String sql = """
                    INSERT INTO passenger (name, passID, mesto, price, tariff)
                    VALUES(?, ?, ?, ?, ?)
                    """;
        PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        for (Passenger p : vh.passengers) {
            stmt.setString(1, p.name);
            stmt.setString(2, p.passID);
            stmt.setString(3, p.mesto);
            stmt.setInt(4, p.price);
            stmt.setString(5, p.ticket.getTariff());
            stmt.executeUpdate();
        }
    }

    public void selectPassengers(VauxHall vh) throws SQLException {
        ArrayList<Passenger> passengers = new ArrayList<>();
        String sql = """
                SELECT name, passID, mesto, price, tariff FROM passenger
                """;
        PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ResultSet rs = stmt.executeQuery();
        while(rs.next()) {
            Passenger p = new Passenger(
                rs.getString("name"),
                rs.getString("passID"),
                rs.getString("mesto"),
                rs.getInt("price"),
                new Ticket(
                        rs.getString("tariff"),
                        rs.getString("mesto"),
                        rs.getInt("price")
                )
            );
            passengers.add(p);
        }
        vh.passengers = passengers;
    }

    public void clearTable(String table) throws SQLException {
        Statement stmt = connection.createStatement();
        stmt.executeUpdate("DELETE FROM " + table);
    }

    public void commit() throws SQLException {
        connection.commit();
    }

    public void close() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }
}
