package bookMyShow;

import bookingAsset.*;
import bookingAsset.paymentStrategy.PaymentStrategy;
import customDataType.Category;
import customDataType.Row;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class BookMyShow {
    List<Theater> theaters;

    public BookMyShow()
    {
        initalizeTheaters();
    }

    public void initalizeTheaters()
    {
        theaters=new ArrayList<>();

        Location location1=new Location("1234","ABCD","Jaipur");
        Theater theater1=new Theater(1,location1);


        Location location2=new Location("4321","DCBA","Jodhpur");
        Theater theater2=new Theater(1,location2);


        Movie movie1=new Movie("Uri:Surgical Strike", LocalDate.of(2020, 1,1), LocalTime.of(2,5,3));
        Movie movie2=new Movie("Kashmir Files", LocalDate.of(2024, 12,12), LocalTime.of(3,4,1));

        List<Seat> seats1=new ArrayList<>();
        seats1.add(new Seat(1, Row.A, Category.GOLD,200.0));
        seats1.add(new Seat(2, Row.B, Category.PLATINUM,300.0));


        List<Seat> seats2=new ArrayList<>();
        seats2.add(new Seat(1, Row.A, Category.GOLD,200.0));
        seats2.add(new Seat(2, Row.B, Category.PLATINUM,300.0));

        Show show11=new Show(movie1,LocalTime.of(2,40),seats1);
        Show show12=new Show(movie2,LocalTime.of(4,40),seats1);

        Screen screen1=new Screen(1);
        screen1.addShow(show11);
        screen1.addShow(show12);
        theater1.addScreen(screen1);

        Screen screen2=new Screen(1);
        screen2.addShow(show11);
        screen2.addShow(show12);
        theater2.addScreen(screen2);

        theaters.add(theater1);
        theaters.add(theater2);
    }

    public List<Show> searchMovie(String city, String movieName)
    {
        List<Theater> filteredTheaters= theaters.stream().filter(t->t.getLocation().getCity().equals(city)).collect(Collectors.toList());
        System.out.println("filteredTheaters:"+filteredTheaters);
        List<Show> availableShows=new ArrayList<>();
        for(Theater t: filteredTheaters)
        {
            for(Screen screen: t.getScreens())
            {
                availableShows.addAll(screen.getAllShowByMovieName(movieName));
            }
        }
        return availableShows;
    }

    public List<Seat> getAllAvaliableSeatForThisShow(Show show)
    {
       return  show.getAllAvailableSeats();
    }

    public Bill bookThisShow(Show show, List<Seat>seats)
    {
        seats.forEach(show::bookSeat);
        Double totalAmount=0.0;
        for(Seat seat:seats)
        {
            totalAmount+=(seat.getPrice());
        }
        return new Bill(totalAmount, new Ticket(seats,show));
    }

    public Ticket payBill(PaymentStrategy paymentStrategy, Bill bill)
    {
        bill.payBill(paymentStrategy);
        return bill.getTicket();
    }
}
