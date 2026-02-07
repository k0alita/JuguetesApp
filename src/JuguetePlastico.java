public class JuguetePlastico extends Juguete {
    private TipoPlastico tipoPlastico;

    public JuguetePlastico(String nombre, String marca, TipoPlastico tipoPlastico) {
        super(nombre, marca);
        this.tipoPlastico = tipoPlastico;
    }

    @Override
    public String toString() {
        return "JuguetePlastico{" +
                "tipoPlastico=" + tipoPlastico +
                '}';
    }
}
