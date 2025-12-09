package bookingAsset;

import customDataType.SeatStatus;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Show {

    Movie movie;
    LocalTime timing;
    List<Seat> allSeats;


    public Show(Movie movie, LocalTime timing, List<Seat> allSeats) {
        this.movie = movie;
        this.timing = timing;
        this.allSeats = allSeats;
    }

    public void addSeat(Seat newSeat)
    {
        this.allSeats.add(newSeat);
    }

    public void bookSeat(Seat seat)
    {
        allSeats.stream().filter(s->s==seat).forEach(seat1 -> seat1.updateSeatStatus(SeatStatus.BOOKED));
    }

    public List<Seat> getAllAvailableSeats()
    {
        return this.allSeats.stream().filter(seat-> seat.getSeatStatus()== SeatStatus.AVAILABLE).collect(Collectors.toList());
    }

    public Movie getMovie() {
        return movie;
    }

    public LocalTime getTiming() {
        return timing;
    }

    public List<Seat> getAllSeats() {
        return allSeats;
    }

    public List<Seat> getBookedSeats() {
        return allSeats.stream().filter(s->s.getSeatStatus()==SeatStatus.BOOKED).collect(Collectors.toList());
    }

    @Override
    public String toString() {
        return "Show{" +
                "movie=" + movie +
                ", timing=" + timing +
                ", allSeats=" + allSeats +
                '}';
    }
}
