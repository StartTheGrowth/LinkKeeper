package keeper.linkkeeper;

import java.util.List;

public class SaveLink extends ManagerLinks {

    public static void recordLink(String category, String link) {
        List<Link> links = getLinks();
        links.add(new Link<>(category, link));
        assignNumbering(links);
        recordObject(links);
    }
}