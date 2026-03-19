package mx.uv.fiee.iinf.paradigmas.code;

import java.util.Iterator;

public class MyMarvelCollection implements Iterable<Film> {

    private final Film[] films;
    int count = 0; // para contar las peliculas y también no pasarnos del tamaño del array films

    // constructor
    public MyMarvelCollection(Film[] film) {
        this.films = film;
    }

    // no se puede usar ArrayList, LinkedList, Map, etc.
    public void add(Film film) {
        if (count < films.length) {
            this.films[count] = film;
            count++;
        }
    }

    // necesario porque después se necesita iterar sobre myCol ya que es de tipo array
    @Override
    public Iterator<Film> iterator() {

        return new Iterator<Film>() {
            private int index = 0;

            @Override
            public boolean hasNext() {
                return index < count;
            }

            @Override
            public Film next() {
                return films[index++];
            }
        };
    }
}
