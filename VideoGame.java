public class VideoGame extends Item {
    private String platform;
    private int numberOfPlayers;

    public VideoGame(String theTitle, String thePlatform, int players, int time) {
        super(theTitle, time);
        platform = thePlatform;
        numberOfPlayers = players;
    }

    public String getPlatform()      { return platform; }
    public int getNumberOfPlayers()  { return numberOfPlayers; }

    @Override
    public boolean matches(String keyword) {
        return super.matches(keyword) || platform.toLowerCase().contains(keyword.toLowerCase());
    }

    @Override
    public void print() {
        System.out.println("Video Game: ");
        super.print();
        System.out.println("    platform: " + platform + ", players: " + numberOfPlayers);
    }
}
