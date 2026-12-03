public class Main {
    public static void main(String[] args) {
        Database db = new Database();

        System.out.println("===== TASK 1: create CDs, videos, database and list =====");
        CD cd1 = new CD("Thriller", "Michael Jackson", 9, 42);
        CD cd2 = new CD("Back in Black", "AC/DC", 10, 42);
        Video v1 = new Video("Inception", "Christopher Nolan", 148);
        Video v2 = new Video("Interstellar", "Christopher Nolan", 169);
        db.addItem(cd1); db.addItem(cd2); db.addItem(v1); db.addItem(v2);
        db.list();

        System.out.println("===== TASK 2: add comment AFTER adding to database =====");
        CD cd3 = new CD("Abbey Road", "The Beatles", 17, 47);
        db.addItem(cd3);
        System.out.println("-- before setComment:");
        cd3.print();
        cd3.setComment("A classic album!");     // same object that is inside the database
        System.out.println("-- after setComment, listing database:");
        db.list();
        System.out.println("Observation: the comment IS shown, because the database stores a");
        System.out.println("REFERENCE to the same object, not a copy.\n");

        System.out.println("===== TASK 3: inherited methods =====");
        CD cd4 = new CD("The Wall", "Pink Floyd", 26, 81);
        cd4.setComment("Inherited from Item");
        cd4.setOwn(true);
        System.out.println("getComment() = " + cd4.getComment());
        System.out.println("getOwn()     = " + cd4.getOwn());
        System.out.println("getTitle()   = " + cd4.getTitle() + "  (all inherited from Item)");
        System.out.println("getArtist()  = " + cd4.getArtist() + "  (defined in CD)\n");

        System.out.println("===== TASK 4: VideoGame class =====");
        VideoGame g1 = new VideoGame("FIFA 23", "PlayStation", 4, 90);
        VideoGame g2 = new VideoGame("Mario Kart", "Nintendo Switch", 4, 60);
        g1.setComment("Great multiplayer"); g1.setOwn(true);
        db.addItem(g1); db.addItem(g2);
        g1.print(); g2.print();

        System.out.println("\n===== TASK 5: search, list and remove =====");
        db.search("nolan");          // all videos by a director
        db.search("beatles");        // all CDs by an artist
        System.out.println("Removing 'Thriller': " + db.remove("Thriller"));
        System.out.println("\nFinal database:\n");
        db.list();
    }
}
