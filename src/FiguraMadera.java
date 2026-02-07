public class FiguraMadera extends JugueteMadera implements Apilables{
    private String color;
    private int numLados;

    public FiguraMadera(String nombre, String marca, String origen, int anio, String color, int numLados) {
        super(nombre, marca, origen, anio);
        this.color = color;
        this.numLados = numLados;
    }

    public String getColor() {
        return color;
    }

    public int getNumLados() {
        return numLados;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setNumLados(int numLados) throws JugueteException{
        if (numLados < 1) {
            throw new JugueteException("Los lados de la figura deben ser mayor a 1");
        }
    }

    @Override
    public void apilar(Juguete otro) throws JugueteException {
        if (otro instanceof FiguraMadera) {
            System.out.println("Se ha apilado " + otro.getNombre() + " sobre " + this.getNombre());
        } else {
            throw new JugueteException("Error: solo puedes apilar Figuras de madera sobre Figuras de madera");
        }
    }

    @Override
    public String toString() {
        return "InstrumentoMusical" + " - " + "Nombre: " +  super.getNombre() + ", " + "Marca: " + super.getMarca() + ", " + "Origen: " + super.getOrigen() + ", " + "Año Tala: " + getAnio() + ", " + "Color: " + color + ", " + "Numero Lados: " + numLados;
    }
}
