package mx.uv.fiee.iinf.paradigmas.code;

public class Film {

    private final String title;
    private int year;

    public Film (String title, int year)
    {
        this.title = title;
        this.year = year;
    }

    // para nomas ver los nombres y no su hash
    @Override
    public String toString()
    {
        return this.title;
    }

}
