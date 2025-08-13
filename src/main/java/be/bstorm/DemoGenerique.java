package be.bstorm;

import java.util.ArrayList;
import java.util.List;

public class DemoGenerique<T> {

    List<T> tList = new ArrayList<T>();

    public void add(T t) {
        tList.add(t);
    }
}
