package keeper.linkkeeper;

import java.util.List;

public class Cleaning extends ManagerLinks {
    public static void deleteOneLink(int id) {
        List<Link> links = getLinks();
        if (id > links.size() || id <= 0) {
            System.out.println("No link found");
        }
        links.remove(id - 1);
        assignNumbering(links);
        recordObject(links);
    }

    public static void deleteGroupOfLinks(String nameGroup) {
        List<Link> links = getLinks();
        links.removeIf(link -> link.getCategory().equals(nameGroup));
        assignNumbering(links);
        recordObject(links);
    }

    public static void deleteAll() {
        List<Link> links = getLinks();
        links.clear();
        recordObject(links);
    }
}
