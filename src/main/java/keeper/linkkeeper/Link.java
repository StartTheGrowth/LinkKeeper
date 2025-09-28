package keeper.linkkeeper;

import java.io.Serial;
import java.io.Serializable;

public class Link implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private int id;
    private String link;

    public Link(String link) {
        this.link = link;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    @Override
    public String toString() {
        return "Link{" +
                "id=" + id +
                ", link='" + link + '\'' +
                '}';
    }
}
