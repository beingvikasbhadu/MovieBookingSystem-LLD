import bookMyShow.BookMyShow;
import bookingAsset.Bill;
import bookingAsset.Seat;
import bookingAsset.Show;
import bookingAsset.Ticket;
import bookingAsset.paymentStrategy.CashPaymentStrategy;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        BookMyShow bookMyShow=new BookMyShow();
        List<Show> shows=bookMyShow.searchMovie("Jodhpur","Kashmir Files");
        List<Seat> getAllAvailableSeats=shows.get(0).getAllAvailableSeats();
        Bill bill=bookMyShow.bookThisShow(shows.get(0),getAllAvailableSeats);
       Ticket ticket= bookMyShow.payBill(new CashPaymentStrategy(),bill);
       System.out.println(ticket);
       System.out.println("after booking show:"+shows.get(0));


    }
}