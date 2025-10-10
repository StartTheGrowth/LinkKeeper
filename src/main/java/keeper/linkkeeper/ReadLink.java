package keeper.linkkeeper;

import java.util.List;

public class ReadLink extends ManagerLinks {
    public static void read() {
        List<Link> links = getLinks();
        if (links.isEmpty()){
            System.out.println("Nothing to read");
        }
        for (Link link : links) {
            System.out.println(link);
        }
    }
}