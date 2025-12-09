package bookingAsset;


import customDataType.Category;
import customDataType.Row;
import customDataType.SeatStatus;

import java.util.Objects;

public class Seat {
    Integer number;
    Row row;
    Category category;
    Double price;
    SeatStatus seatStatus;


    public Seat(Integer number, Row row, Category category, Double price) {
        this.number = number;
        this.row = row;
        this.category = category;
        this.price = price;
        this.seatStatus=SeatStatus.AVAILABLE;
    }

    public void updateSeatStatus(SeatStatus newStatus)
    {
        this.seatStatus=newStatus;
    }

    public Integer getNumber() {
        return number;
    }

    public Row getRow() {
        return row;
    }

    public Category getCategory() {
        return category;
    }

    public Double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Seat{" +
                "number=" + number +
                ", row=" + row +
                ", category=" + category +
                ", price=" + price +
                ", seatStatus=" + seatStatus +
                '}';
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public SeatStatus getSeatStatus()
    {
        return this.seatStatus;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Seat seat = (Seat) o;
        return Objects.equals(number, seat.number) && row == seat.row && category == seat.category;
    }

    @Override
    public int hashCode() {
        return Objects.hash(number, row, category, price, seatStatus);
    }
}
