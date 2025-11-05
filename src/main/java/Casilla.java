// Casilla.java
public class Casilla {
    public static final char vivo = '■';
    public static final char muerto = '□';
    boolean viva;

    public Casilla(boolean estado) {
        this.viva = estado;
    }

    public void morir() {
        this.viva = false;
    }

    public void vivir() {
        this.viva = true;
    }
}