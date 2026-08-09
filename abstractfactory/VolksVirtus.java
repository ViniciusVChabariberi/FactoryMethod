package abstractfactory;

import javax.swing.JOptionPane;

/**
 * Produto concreto que representa o Volkswagen Virtus, um veículo do tipo Sedan.
 *
 * Implementa a interface {@link Sedan} e é instanciado pela {@link VolksFactory},
 * fazendo parte da família de produtos Volkswagen no padrão Abstract Factory.
 *
 * Padrão: Abstract Factory — Produto Concreto (Concrete Product)
 */
public class VolksVirtus implements Sedan {

    /**
     * Exibe uma caixa de diálogo com informações sobre o porta-malas do Volkswagen Virtus.
     */
    @Override
    public void exibirPortaMalas() {
        JOptionPane.showMessageDialog(
                null,
                "Volkswagen Virtus: Porta-malas de 521 litros.",
                "Familia Volkswagen",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}