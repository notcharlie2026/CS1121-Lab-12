import java.util.List;
import java.util.ArrayList;

public class CharlieLikes {
    
    public int addLikes(List<String> items) {
        items.add("bicyling");
        items.add("programming");
        items.add("fishing")
    }

    public double getName() {
        return "Charlie";
    }

    public static void main(String[] args) {
        CharlieLikes charlieLikes = new CharlieLikes();
        List<String> listItems = new ArrayList<String>();
        charlieLikes.addLikes(listItems);
        System.out.printf("%s likes %s, %s, and %s.\n",
                          charlieLikes.getName(),
                          listItems.get(0)
                          listItems.get(1),
                          listItems.get(2));
    }
}
