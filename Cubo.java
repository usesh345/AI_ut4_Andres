import javax.swing.*;

/**
 * The type Cubo.
 */
public class Cubo {
    private float lado;

    /**
     * Instantiates a new Cubo.
     */
    public Cubo() {
    }

    /**
     * Instantiates a new Cubo.
     *
     * @param lado the lado
     */
    public Cubo(float lado) {
        this.lado = lado;
    }

    /**
     * Gets lado.
     *
     * @return the lado
     */
    public float getLado() {
        return lado;
    }

    /**
     * Sets lado.
     *
     * @param lado the lado
     */
    public void setLado(float lado) {
        this.lado = lado;
    }

    /**
     * Calcular area base float.
     *
     * @return the float
     */
    public float calcularAreaBase(){
        return lado*lado;
    }

    /**
     * Calcular volumen float.
     *
     * @return the float
     */
    public float calcularVolumen(){
        return lado*lado*lado;
    }

    /**
     * Solicitar valor lado.
     */
    public void solicitarValorLado() {
        String valor = JOptionPane.showInputDialog("Digite el valor de lado");
        this.lado = Float.parseFloat(valor);
    }

    /**
     * Mostrar area.
     */
    public void mostrarArea() {
        JOptionPane.showMessageDialog(null,"Area de la base"+ calcularAreaBase());
    }

    /**
     * Mostrar volumen.
     */
    public void mostrarVolumen() {
        JOptionPane.showMessageDialog(null,"VolumeN"+ calcularVolumen());
    }
}


