package tn.esprit.gestionzoo;

import java.util.List;

public interface CRUD<T> {
    T create(T t);

    List<T> read(T t);
}
