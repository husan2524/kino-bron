// Film
public class Movie {
    String title;
    String genre;
    int duration;   // daqiqada
    int price;      // oddiy chipta narxi

    Movie(String title, String genre, int duration, int price) {
        this.title = title;
        this.genre = genre;
        this.duration = duration;
        this.price = price;
    }

    public String toString() {
        return title + " (" + genre + ", " + duration + " daqiqa) - " + price + " so'm";
    }
}
