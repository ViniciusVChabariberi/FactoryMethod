package abstractfactory;
import javax.swing.JOptionPane;

public class VolksVirtus implements Sedan {
    @Override
    public void exibirPortaMalas() {
        JOptionPane.showMessageDialog(null, "Volkswagen Virtus: Porta-malas de 521 litros.", "Familia Volkswagen", JOptionPane.INFORMATION_MESSAGE);
    }
}