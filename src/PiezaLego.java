public class PiezaLego extends JuguetePlastico implements Apilables{
    private int longitud;
    private String color;

    public PiezaLego(String nombre, String marca, int longitud, String color) {
        super(nombre, marca, TipoPlastico.ABS);
        this.longitud = longitud;
        this.color = color;
    }

    public int getLongitud() {
        return longitud;
    }

    public void setLongitud(int longitud) throws JugueteException{
        if (longitud < 0) {
            throw new JugueteException("La unidad de medida debe ser mayor a 0");
        }
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public void apilar(Juguete otro) throws JugueteException {
        if (otro instanceof PiezaLego) {
            System.out.println("Se ha apilado " + otro.getNombre() + " sobre " + this.getNombre());
        } else {
            throw new JugueteException("Error: solo puedes apilar piezas de lego sobre piezas de lego");
        }
    }

    @Override
    public String toString() {
        return "PiezaLego" + " - " + "Nombre: " +  super.getNombre() + ", " + "Marca: " + super.getMarca() + ", " + "Longitud: " + longitud + ", " + "Color: " + color;

    }
}
