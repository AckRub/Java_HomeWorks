public class Main {
    public static void main(String[] args) {
        Movie m1 = new Movie("jeison",-5);
        Movie m2 = new Movie("rubin",100, Movie.genres.HORROR);
        System.out.println(m1.toString());
        System.out.println(m2.toString());
    }
}