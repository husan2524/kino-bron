// Chipta
public class Ticket {
    Movie movie;
    Customer customer;
    int row;
    int seat;
    int price;

    Ticket(Movie movie, Customer customer, int row, int seat, int price) {
        this.movie = movie;
        this.customer = customer;
        this.row = row;
        this.seat = seat;
        this.price = price;
    }

    void print() {
        System.out.println("Chipta: " + movie.title + " | " + customer.name
                + " | " + row + "-qator, " + seat + "-o'rin | " + price + " so'm");
    }
}
