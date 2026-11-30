public class Movie {
    public enum genres {
        UNKOWN,
        ACTYION,
        HORROR,
        DRAMA,
        COMEDY
    }

    private String title;
    private int duration = 90;
    private genres genre = genres.UNKOWN;

    private static int next_id = 1;
    private final int id;


    public Movie(String title, int duration) {
        this.title = title;
        setDuration(duration);
        id = next_id;
        next_id++;
    }

    public Movie(String title, int duration, genres genre) {
        this.title = title;
        setDuration(duration);
        this.genre = genre;
        id = next_id;
        next_id++;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        if (duration <= 0)
            return;
        this.duration = duration;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "title='" + title + '\'' +
                ", duration=" + duration +
                ", genre=" + genre +
                ", id=" + id +
                '}';
    }
}
