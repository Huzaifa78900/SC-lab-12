public class Video extends Item {
    private String director;

    public Video(String theTitle, String theDirector, int time) {
        super(theTitle, time);
        director = theDirector;
    }

    public String getDirector() { return director; }

    @Override
    public boolean matches(String keyword) {
        return super.matches(keyword) || director.toLowerCase().contains(keyword.toLowerCase());
    }

    @Override
    public void print() {
        System.out.println("Video: ");
        super.print();
        System.out.println("    director: " + director);
    }
}
