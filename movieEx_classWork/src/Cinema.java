public class Cinema {
    private String name;
    private Movie[] movies = new Movie[10];

    public boolean addMovie(Movie movie) {
        if (movie == null)
            return false;

        int i;

        for (i = 0; i < movies.length; i++){
            if (movies[i] != null)
                continue;
            movies[i] = movie;
            return true;
        }

        return false;
    }

    public Movie findMovie(String title){
        for (int i = 0; i < movies.length; i++){
            if (title.equalsIgnoreCase(movies[i].getTitle()))
                return movies[i];
        }
        return null;
    }

    public void printMovies() {
        for (int i = 0; i < movies.length; i++){
            if (movies[i] == null)
                return;
            System.out.println(movies[i].toString());
        }
    }

    public void printMovies(Movie.Genre genre) {
        for (int i = 0; i < movies.length; i++) {
            if (movies[i] == null)
                return;

            if (movies[i].getGenre() != genre)
                continue;

            System.out.println(movies[i].toString());
        }
    }

    public double getAverageDuration() {
        double sum = 0;
        double count = 0;
        for (int i = 0; i < movies.length; i++) {
            if (movies[i] == null)
                break;
            sum += movies[i].getDuration();
            count++;
        }
        if (count!=0)
            return sum/count;

        return -1; //no movies
    }
}
