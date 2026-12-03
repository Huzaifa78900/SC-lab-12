import java.util.ArrayList;
import java.util.Iterator;

/**
 * Stores Items (CDs, Videos, VideoGames) using ONE list thanks to polymorphism.
 */
public class Database {
    private ArrayList<Item> items;

    public Database() { items = new ArrayList<Item>(); }

    public void addItem(Item theItem) { items.add(theItem); }

    public void list() {
        for (Item item : items) {
            item.print();      // polymorphic call: runs CD/Video/VideoGame print()
            System.out.println();
        }
    }

    public void search(String keyword) {
        System.out.println("Search results for \"" + keyword + "\":");
        for (Item item : items) {
            if (item.matches(keyword)) { item.print(); System.out.println(); }
        }
    }

    public boolean remove(String title) {
        Iterator<Item> it = items.iterator();
        while (it.hasNext()) {
            if (it.next().getTitle().equalsIgnoreCase(title)) { it.remove(); return true; }
        }
        return false;
    }
}
