public class Movie {
    public enum genres {
        UNKOWN,
        ACTYION,
        HORROR,
        DRAMA,
        COMEDY
    }

    private String title;
    private int duration;
    private genres genre = genres.UNKOWN;

    private static int next_id = 1;
    private final int id;


    public Movie(String title, int duration) {
        this.title = title;
        this.duration = duration;
        id = next_id;
        next_id++;
    }

    public Movie(String title, int duration, genres genre) {
        this.title = title;
        this.duration = duration;
        this.genre = genre;
        id = next_id;
        next_id++;
    }

}
