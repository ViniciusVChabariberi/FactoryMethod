package factorymethod;

import javax.swing.JOptionPane;

/**
 * Implementação concreta do produto {@link Veiculo} que representa uma moto.
 *
 * Esta classe é instanciada pela {@link VeiculoFactory} quando o tipo
 * solicitado é "MOTO", seguindo o padrão Factory Method.
 *
 * Padrão: Factory Method — Produto Concreto (Concrete Product)
 */
public class Moto implements Veiculo {

    /**
     * Exibe uma caixa de diálogo com os detalhes da moto.
     */
    @Override
    public void exibirDetalhes() {
        JOptionPane.showMessageDialog(
                null,
                "Veiculo: MOTO\nTipo: Veiculo de 2 rodas.",
                "Factory Method",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}