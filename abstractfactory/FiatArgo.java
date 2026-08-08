package abstractfactory;
import javax.swing.JOptionPane;

public class FiatArgo implements Hatch {
    @Override
    public void exibirConsumo() {
        JOptionPane.showMessageDialog(null, "O Fiat Argo possui um consumo medio de 12 km/l na cidade e 14 km/l na estrada.", "Familia Fiat", JOptionPane.INFORMATION_MESSAGE);
    }
}