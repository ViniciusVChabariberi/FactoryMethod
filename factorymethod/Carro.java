package factorymethod;

import javax.swing.JOptionPane;

public class Carro implements Veiculo {

    @Override
    public void exibirDetalhes() {
        JOptionPane.showMessageDialog(null, "Veiculo: CARRO\nTipo: Automovel de 4 rodas.", "Factory Method", JOptionPane.INFORMATION_MESSAGE);
    }
}