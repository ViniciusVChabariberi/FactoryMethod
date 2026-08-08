package abstractfactory;
import javax.swing.JOptionPane;

public class VolksPolo implements Hatch {
    @Override
    public void exibirConsumo() {
        JOptionPane.showMessageDialog(null, "VW Polo: Consumo medio de 13.5 km/l.", "Familia Volkswagen", JOptionPane.INFORMATION_MESSAGE);
    }
}