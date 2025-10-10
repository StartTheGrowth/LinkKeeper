package keeper.linkkeeper;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public abstract class ManagerLinks {
    private static final String PATH = "src\\main\\resources\\links.dat";

    public static void recordObject(List<Link> links) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(PATH))) {
            oos.writeObject(links);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    protected static List<Link> getLinks() {
        File file = new File(PATH);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Link>) ois.readObject();
        } catch (EOFException e) {
            return new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            e.getMessage();
            return new ArrayList<>();
        }
    }

    public static void assignNumbering(List<Link> links) {
        int numberOfLink = 0;
        for (Link link : links) {
            numberOfLink++;
            link.setId(numberOfLink);
        }
    }
}
