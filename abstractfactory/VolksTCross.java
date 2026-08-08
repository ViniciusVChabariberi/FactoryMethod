package abstractfactory;
import javax.swing.JOptionPane;

public class VolksTCross implements SUV {
    @Override
    public void exibirDetalhesSUV() {
        JOptionPane.showMessageDialog(null, "Volkswagen T-Cross: SUV com excelente espaço interno.", "Familia Volkswagen", JOptionPane.INFORMATION_MESSAGE);
    }
}