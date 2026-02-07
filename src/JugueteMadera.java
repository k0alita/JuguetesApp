public class JugueteMadera extends Juguete {
    private String origen;
    private int anio;

    public JugueteMadera(String nombre, String marca, String origen, int anio) {
        super(nombre, marca);
        this.origen = origen;
        this.anio = anio;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

    @Override
    public String toString() {
        return "JugueteMadera{" +
                "origen='" + origen + '\'' +
                ", anio=" + anio +
                '}';
    }
}
