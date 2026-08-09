package abstractfactory;

import javax.swing.JOptionPane;

/**
 * Produto concreto que representa o Volkswagen T-Cross, um veículo do tipo SUV.
 *
 * Implementa a interface {@link SUV} e é instanciado pela {@link VolksFactory},
 * fazendo parte da família de produtos Volkswagen no padrão Abstract Factory.
 *
 * Padrão: Abstract Factory — Produto Concreto (Concrete Product)
 */
public class VolksTCross implements SUV {

    /**
     * Exibe uma caixa de diálogo com informações e detalhes do Volkswagen T-Cross.
     */
    @Override
    public void exibirDetalhesSUV() {
        JOptionPane.showMessageDialog(
                null,
                "Volkswagen T-Cross: SUV com excelente espaco interno.",
                "Familia Volkswagen",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}