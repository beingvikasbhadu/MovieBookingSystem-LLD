package bookingAsset;

import java.util.List;
import java.util.UUID;

public class Ticket {
    String id;
    List<Seat> bookedSeats;
    Show show;

    public Ticket(List<Seat> bookedSeats, Show show) {
        this.bookedSeats = bookedSeats;
        this.id= UUID.randomUUID().toString();
        this.show = show;
    }

    public String getId() {
        return id;
    }

    public List<Seat> getBookedSeats() {
        return bookedSeats;
    }

    public Show getShow() {
        return show;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "id='" + id + '\'' +
                ", bookedSeats=" + bookedSeats +
                ", show=" + show +
                '}';
    }
}
