import java.util.ArrayList;

// Kino zali: o'rindiqlar va sotilgan chiptalar
public class CinemaHall {
    String name;
    Movie movie;
    boolean[][] seats;   // true - band, false - bo'sh
    ArrayList<Ticket> tickets = new ArrayList<>();

    CinemaHall(String name, int rows, int seatsInRow, Movie movie) {
        this.name = name;
        this.movie = movie;
        this.seats = new boolean[rows][seatsInRow];
    }

    // Zaldagi o'rindiqlarni ko'rsatish: [ ] - bo'sh, [X] - band
    void showSeats() {
        System.out.println("\n" + name + " - " + movie.title);
        for (int i = 0; i < seats.length; i++) {
            System.out.print((i + 1) + "-qator: ");
            for (int j = 0; j < seats[i].length; j++) {
                System.out.print(seats[i][j] ? "[X]" : "[ ]");
            }
            if (i == seats.length - 1) {
                System.out.print("  VIP");
            }
            System.out.println();
        }
    }

    // Narx: oxirgi qator VIP (+50%), talabaga -20%
    int calcPrice(int row, Customer c) {
        int price = movie.price;
        if (row == seats.length) {
            price = price * 150 / 100;
        }
        if (c.student) {
            price = price * 80 / 100;
        }
        return price;
    }

    // Chiptani band qilish
    Ticket book(Customer c, int row, int seat) {
        if (row < 1 || row > seats.length || seat < 1 || seat > seats[0].length) {
            System.out.println("Bunday o'rin yo'q: " + row + "-qator, " + seat + "-o'rin");
            return null;
        }
        if (seats[row - 1][seat - 1]) {
            System.out.println("Band: " + row + "-qator, " + seat + "-o'rin allaqachon sotilgan");
            return null;
        }
        seats[row - 1][seat - 1] = true;
        Ticket t = new Ticket(movie, c, row, seat, calcPrice(row, c));
        tickets.add(t);
        t.print();
        return t;
    }

    // Bo'sh o'rindiqlar soni
    int freeSeats() {
        int count = 0;
        for (boolean[] row : seats) {
            for (boolean s : row) {
                if (!s) count++;
            }
        }
        return count;
    }

    // Sotilgan chiptalardan tushum
    int totalIncome() {
        int sum = 0;
        for (Ticket t : tickets) {
            sum += t.price;
        }
        return sum;
    }
}
