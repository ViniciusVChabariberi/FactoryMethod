package abstractfactory;
import javax.swing.JOptionPane;

public class FiatCronos implements Sedan {
    @Override
    public void exibirPortaMalas() {
        JOptionPane.showMessageDialog(null, "O Fiat Cronos possui um porta-malas de 525 litros.", "Familia Fiat", JOptionPane.INFORMATION_MESSAGE);
    }
}