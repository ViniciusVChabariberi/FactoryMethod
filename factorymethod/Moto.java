package factorymethod;

import javax.swing.JOptionPane;

public class Moto implements Veiculo {

    @Override
    public void exibirDetalhes() {
        JOptionPane.showMessageDialog(null, "Veiculo: MOTO\nTipo: Veiculo de 2 rodas.", "Factory Method", JOptionPane.INFORMATION_MESSAGE);
    }
}