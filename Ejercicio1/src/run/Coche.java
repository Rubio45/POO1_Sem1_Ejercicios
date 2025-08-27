package run;

public class Coche {

    private String marca;
    private String modelo;
    private int annio;

    public Coche(String marca, String modelo, int annio) {
        this.marca = marca;
        this.modelo = modelo;
        this.annio = annio;
    }
    public Coche() { }

    public void mostrarInfo() {
        System.out.println("Marca: " + this.marca);
        System.out.println("Modelo: " + this.modelo);
        System.out.println("Annio: " + this.annio);
    }
}
