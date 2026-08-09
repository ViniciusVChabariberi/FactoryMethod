package abstractfactory;

import javax.swing.JOptionPane;

/**
 * Produto concreto que representa o Fiat Pulse, um veículo do tipo SUV.
 *
 * Implementa a interface {@link SUV} e é instanciado pela {@link FiatFactory},
 * fazendo parte da família de produtos Fiat no padrão Abstract Factory.
 *
 * Padrão: Abstract Factory — Produto Concreto (Concrete Product)
 */
public class FiatPulse implements SUV {

    /**
     * Exibe uma caixa de diálogo com informações e detalhes do Fiat Pulse.
     */
    @Override
    public void exibirDetalhesSUV() {
        JOptionPane.showMessageDialog(
                null,
                "O Fiat Pulse eh um SUV compacto com motor turbo de 1.0 litro, oferecendo desempenho agil e eficiente.",
                "Familia Fiat",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}