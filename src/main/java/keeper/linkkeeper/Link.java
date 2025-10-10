package keeper.linkkeeper;

import java.io.Serial;
import java.io.Serializable;

public class Link<T, V> implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private int id;
    private final T category;
    private final V link;

    public Link(T category, V link) {
        this.category = category;
        this.link = link;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public T getCategory() {
        return category;
    }

    public V getLink() {
        return link;
    }

    @Override
    public String toString() {
        return "Link{" +
                "id=" + id +
                ", category=" + category +
                ", link=" + link +
                '}';
    }
}