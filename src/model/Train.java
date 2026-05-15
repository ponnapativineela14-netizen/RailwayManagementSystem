
package model;

import java.sql.Time;

public class Train {
    public int id, totalSeats, availableSeats;
    public String name, source, destination, type;
    public Time departure, arrival;

    public Train() {}
    public Train(int id, String name, String source, String destination,
                 Time departure, Time arrival, int totalSeats, int availableSeats, String type) {
        this.id = id; this.name = name; this.source = source; this.destination = destination;
        this.departure = departure; this.arrival = arrival;
        this.totalSeats = totalSeats; this.availableSeats = availableSeats; this.type = type;
    }
}
