public class Movie {
    private String title;
    private String cast;
    private String director;
    private String overview;
    private int runtime;
    private double userRating;

    public Movie(String[] info) {
        title = info[0];
        cast = info[1];
        director = info[2];
        overview = info[3];
        runtime = Integer.parseInt(info[4]);
        userRating = Double.parseDouble(info[5]);
    }

    public String getTitle() {
        return title;
    }

    public String getCast() {
        return cast;
    }

    public String getDirector() {
        return director;
    }

    public String getOverview() {
        return overview;
    }

    public int getRuntime() {
        return runtime;
    }

    public double getUserRating() {
        return userRating;
    }

    @Override
    public String toString() {
        return "TITLE: " + title +
                "\nCAST: " + cast +
                "\nDIRECTOR: " + director +
                "\nOVERVIEW: " + overview +
                "\nRUNTIME: " + runtime +
                "\nUSER RATING: " + userRating;
    }
}
