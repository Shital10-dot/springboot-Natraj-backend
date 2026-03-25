package Natraj.example.Natraj.DTO;

public class SeatCountDTO {

    private long booked;
    private long available;
    private long notAvailable;
    private long cart;

    public long getBooked() { return booked; }
    public void setBooked(long booked) { this.booked = booked; }

    public long getAvailable() { return available; }
    public void setAvailable(long available) { this.available = available; }

    public long getNotAvailable() { return notAvailable; }
    public void setNotAvailable(long notAvailable) { this.notAvailable = notAvailable; }

    public long getCart() { return cart; }
    public void setCart(long cart) { this.cart = cart; }
}