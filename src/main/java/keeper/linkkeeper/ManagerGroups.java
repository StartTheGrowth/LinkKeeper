package keeper.linkkeeper;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ManagerGroups {
    private static final String PATH = "src\\main\\resources\\groups-list.txt";

    public static void registerGroup(String name) {
        List<Group> groups = groupList();
        groups.add(new Group(name));
        writeObject(groups);
    }

    public static void deleteGroup(String name) {
        List<Group> groups = groupList();
        groups.removeIf(group -> group.getGroupName().equals(name));
        writeObject(groups);
        Cleaning.deleteGroupOfLinks(name);
    }

    private static void writeObject(List<Group> groups) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(PATH, false))) {
            oos.writeObject(groups);
        } catch (IOException e) {
            System.out.println("Неудачная попытка создания объекта");
        }
    }

    public static List<Group> groupList() {
        File file = new File(PATH);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Group>) ois.readObject();
        } catch (EOFException e) {
            return new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}