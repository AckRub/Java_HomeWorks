public class Movie {
    public enum Genre {
        UNKOWN,
        ACTYION,
        HORROR,
        DRAMA,
        COMEDY
    }

    private String title;
    private int duration = 90;
    private Genre genre = Genre.UNKOWN;

    private static int next_id = 1;
    private final int id;


    public Movie(String title, int duration) {
        this.title = title;
        setDuration(duration);
        id = next_id;
        next_id++;
    }

    public Movie(String title, int duration, Genre genre) {
        this.title = title;
        setDuration(duration);
        this.genre = genre;
        id = next_id;
        next_id++;
    }

    public int getDuration() {
        return duration;
    }

    public String getTitle() {
        return title;
    }

    public Genre getGenre() {
        return genre;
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
