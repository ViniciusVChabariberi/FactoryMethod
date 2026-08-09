package abstractfactory;

import javax.swing.JOptionPane;

/**
 * Produto concreto que representa o Volkswagen Polo, um veículo do tipo Hatch.
 *
 * Implementa a interface {@link Hatch} e é instanciado pela {@link VolksFactory},
 * fazendo parte da família de produtos Volkswagen no padrão Abstract Factory.
 *
 * Padrão: Abstract Factory — Produto Concreto (Concrete Product)
 */
public class VolksPolo implements Hatch {

    /**
     * Exibe uma caixa de diálogo com informações sobre o consumo do VW Polo.
     */
    @Override
    public void exibirConsumo() {
        JOptionPane.showMessageDialog(
                null,
                "VW Polo: Consumo medio de 13.5 km/l.",
                "Familia Volkswagen",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}