import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        File f = new File("movies_data.csv");
        Scanner s = new Scanner(f);
        ArrayList<Movie> movies = new ArrayList<>();
        s.nextLine();
        while (s.hasNextLine()) {
            movies.add(new Movie(s.nextLine().split(",")));
        }
        System.out.println("Number of movies: " + movies.size());
        System.out.println();
        System.out.println(movies.get(2));
        System.out.println();
        System.out.println(movies.get(4998));

        double totRuntime = 0;
        double totRating = 0;
        for (Movie movie: movies) {
            totRuntime += movie.getRuntime();
            totRating += movie.getUserRating();
        }
        System.out.println("Average runtime: " + totRuntime / movies.size());
        System.out.println("Average rating: " + totRating / movies.size());
    }
}
