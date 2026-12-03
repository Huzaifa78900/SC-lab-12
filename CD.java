public class CD extends Item {
    private String artist;
    private int numberOfTracks;

    public CD(String theTitle, String theArtist, int tracks, int time) {
        super(theTitle, time);
        artist = theArtist;
        numberOfTracks = tracks;
    }

    public String getArtist()       { return artist; }
    public int getNumberOfTracks()  { return numberOfTracks; }

    @Override
    public boolean matches(String keyword) {
        return super.matches(keyword) || artist.toLowerCase().contains(keyword.toLowerCase());
    }

    @Override
    public void print() {
        System.out.println("CD: ");
        super.print();
        System.out.println("    artist: " + artist + ", tracks: " + numberOfTracks);
    }
}
