package bookingAsset;

import customDataType.SeatStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Screen {
    Integer number;

    List<Show> shows=new ArrayList<>();

    public Screen(Integer number) {
        this.number = number;


    }

    public Integer getNumber() {
        return number;
    }


    public List<Show> getShows() {
        return shows;
    }



    public void addShow(Show show) {
        this.shows.add(show);
    }

    public void removeShow(Show show) {
        this.shows.remove(show);
    }

   public List<Show> getAllShowByMovieName(String movieName)
   {
       return this.shows.stream().filter(show->show.getMovie().getName().equals(movieName)).collect(Collectors.toList());
   }
    public void bookSeats(List<Seat>bookedSeats)
    {
        bookedSeats.forEach(seat -> seat.updateSeatStatus(SeatStatus.BOOKED));
    }




}
