package Exceptions.Libros;
public class ExceptionColumnaDuplicada extends RuntimeException {
    private final String columnaDuplicada;
    public ExceptionColumnaDuplicada(String columna) {
        super("Valor duplicado en la columna: " + columna);
        this.columnaDuplicada = columna;
    }
    public String getColumnaDuplicada() {
        return columnaDuplicada;
    }
}