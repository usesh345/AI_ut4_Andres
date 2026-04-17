import javax.swing.*;

/**
 * The type Main.
 */
public class Main {

    /**
     * The entry point of application.
     *
     * @param args the input arguments
     */
    public static void main(String[] args) {

        Cubo cubo1 = new Cubo(3);
        Cubo cubo2 = new Cubo(5);
        Cubo cubo3 = new Cubo(2);

        float resultado1 = cubo1.calcularVolumen();
        float resultado2 = cubo2.calcularVolumen();
        float resultado3 = cubo3.calcularVolumen();

        float mayor = Math.max(resultado1, Math.max(resultado2, resultado3));

        JOptionPane.showMessageDialog(null,"Volume Mayor "+ mayor);
    }
}


