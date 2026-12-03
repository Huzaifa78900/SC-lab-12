/**
 * Superclass: common fields and methods of all multimedia items (CD, Video, VideoGame).
 */
public class Item {
    private String title;
    private int playingTime;   // in minutes
    private boolean gotIt;
    private String comment;

    public Item(String theTitle, int time) {
        title = theTitle;
        playingTime = time;
        gotIt = false;
        comment = "<no comment>";
    }

    public void setComment(String comment) { this.comment = comment; }
    public String getComment()             { return comment; }
    public void setOwn(boolean ownIt)      { gotIt = ownIt; }
    public boolean getOwn()                { return gotIt; }
    public String getTitle()               { return title; }
    public int getPlayingTime()            { return playingTime; }

    /** Used by Database.search(): subclasses extend it to also match artist/director etc. */
    public boolean matches(String keyword) {
        return title.toLowerCase().contains(keyword.toLowerCase());
    }

    public void print() {
        System.out.print("title: " + title + " (" + playingTime + " mins)");
        if (gotIt) System.out.println("*");
        else       System.out.println();
        System.out.println("    " + comment);
    }
}
