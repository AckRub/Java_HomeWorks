public class Main {
    public static void main(String[] args) {
        Movie movie1 = new Movie("Avengers",180);
        Movie movie2 = new Movie("spiderman", -120);
        Movie movie3 = new Movie("The Saw",-90, Movie.Genre.HORROR);
        Movie movie4 = new Movie("Mr.Bean",200, Movie.Genre.COMEDY);

        Cinema cinema = new Cinema();

        cinema.addMovie(movie1);
        cinema.addMovie(movie2);
        cinema.addMovie(movie3);
        cinema.addMovie(movie4);

        cinema.printMovies(Movie.Genre.COMEDY);

       Movie temp = cinema.findMovie("Spiderman");
       temp.setDuration(200);
       System.out.println(temp.toString());

        temp.setDuration(-100);
        System.out.println(temp.toString());

        movie1.setDuration(1000);
        System.out.println(cinema.findMovie("Avengers"));

    }
}