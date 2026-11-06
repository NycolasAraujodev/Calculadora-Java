import ui.CalculadoraGUI;

public class Calculadora {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            CalculadoraGUI calculadora = new CalculadoraGUI();
            calculadora.iniciar();
        });
    }
}
