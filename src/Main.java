import java.util.ArrayList;

// Kino chiptalarini bron qilish tizimi
// Talaba: Xojayev Xusan, DI-223 guruh
public class Main {
    public static void main(String[] args) {
        // 1. Filmlar ro'yxati
        ArrayList<Movie> movies = new ArrayList<>();
        movies.add(new Movie("Avatar 3", "Fantastika", 190, 50000));
        movies.add(new Movie("Shum bola", "Komediya", 95, 30000));
        movies.add(new Movie("Mumiyo", "Sarguzasht", 120, 40000));

        System.out.println("--- Filmlar ro'yxati ---");
        for (int i = 0; i < movies.size(); i++) {
            System.out.println((i + 1) + ". " + movies.get(i));
        }

        // 2. Zal va o'rindiqlar (4 qator, har birida 6 o'rin)
        CinemaHall zal = new CinemaHall("1-zal", 4, 6, movies.get(0));

        Customer c1 = new Customer("Aziz", "+998 90 123 45 67", false);
        Customer c2 = new Customer("Malika", "+998 93 765 43 21", true);
        Customer c3 = new Customer("Bekzod", "+998 97 111 22 33", false);

        // 3. Chiptalarni band qilish
        System.out.println("\n--- Bron qilish ---");
        zal.book(c1, 2, 3);
        zal.book(c1, 2, 4);
        zal.book(c2, 3, 1);
        zal.book(c3, 4, 5);      // VIP qator
        zal.book(c2, 2, 3);      // band o'rin
        zal.book(c3, 7, 1);      // bunday qator yo'q

        // 4. Bo'sh o'rinlar va narx
        zal.showSeats();
        System.out.println("\nBo'sh o'rinlar: " + zal.freeSeats() + " ta");
        System.out.println("Sotilgan chiptalar: " + zal.tickets.size() + " ta");
        System.out.println("Umumiy tushum: " + zal.totalIncome() + " so'm");
    }
}
