package abstractfactory;
import javax.swing.JOptionPane;

public class FiatPulse implements SUV {
    @Override
    public void exibirDetalhesSUV() {
        JOptionPane.showMessageDialog(null, "O Fiat Pulse eh um SUV compacto com motor turbo de 1.0 litro, oferecendo desempenho agil e eficiente.", "Familia Fiat", JOptionPane.INFORMATION_MESSAGE);
    }
}