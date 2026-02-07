public class InstrumentoMusical extends JugueteMadera {
    private int edadMinima;

    public InstrumentoMusical(String nombre, String marca, String origen, int anio, int edadMinima) {
        super(nombre, marca, origen, anio);
        this.edadMinima = edadMinima;
    }

    public int getEdadMinima() {
        return edadMinima;
    }

    public void setEdadMinima(int edadMinima) throws JugueteException {
        if (edadMinima < 0) {
            throw new JugueteException("La edad minima tiene que ser mayor que 0");
        }
    }

    @Override
    public String toString() {
        return "InstrumentoMusical" + " - " + "Nombre: " +  super.getNombre() + ", " + "Marca: " + super.getMarca() + ", " + "Origen: " + super.getOrigen() + ", " + "Año Tala: " + getAnio() + ", " + "Edad Minima: " + edadMinima;
    }
}
