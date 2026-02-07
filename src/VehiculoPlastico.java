public class VehiculoPlastico extends JuguetePlastico{
    private int numRuedas;

    public VehiculoPlastico(String nombre, String marca, int numRuedas) {
        super(nombre, marca, TipoPlastico.PVC);
        this.numRuedas = numRuedas;
    }

    public int getNumRuedas() {
        return numRuedas;
    }

    public void setNumRuedas(int numRuedas) throws JugueteException{
        if (numRuedas < 0) {
            throw new JugueteException("Las ruedas del vehiculo deben ser mayor que 0");
        }
    }

    @Override
    public String toString() {
        return "VehiculoPlastico" + " - " + "Nombre: " +  super.getNombre() + ", " + "Marca: " + super.getMarca() + ", " + "Numero ruedas: " + numRuedas;
    }
}
