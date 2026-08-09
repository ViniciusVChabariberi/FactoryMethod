package factorymethod;

import javax.swing.JOptionPane;

/**
 * Implementação concreta do produto {@link Veiculo} que representa um carro.
 *
 * Esta classe é instanciada pela {@link VeiculoFactory} quando o tipo
 * solicitado é "CARRO", seguindo o padrão Factory Method.
 *
 * Padrão: Factory Method — Produto Concreto (Concrete Product)
 */
public class Carro implements Veiculo {

    /**
     * Exibe uma caixa de diálogo com os detalhes do carro.
     */
    @Override
    public void exibirDetalhes() {
        JOptionPane.showMessageDialog(
                null,
                "Veiculo: CARRO\nTipo: Automovel de 4 rodas.",
                "Factory Method",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}