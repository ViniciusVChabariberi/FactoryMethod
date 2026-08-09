package abstractfactory;

import javax.swing.JOptionPane;

/**
 * Produto concreto que representa o Fiat Argo, um veículo do tipo Hatch.
 *
 * Implementa a interface {@link Hatch} e é instanciado pela {@link FiatFactory},
 * fazendo parte da família de produtos Fiat no padrão Abstract Factory.
 *
 * Padrão: Abstract Factory — Produto Concreto (Concrete Product)
 */
public class FiatArgo implements Hatch {

    /**
     * Exibe uma caixa de diálogo com informações sobre o consumo do Fiat Argo.
     */
    @Override
    public void exibirConsumo() {
        JOptionPane.showMessageDialog(
                null,
                "O Fiat Argo possui um consumo medio de 12 km/l na cidade e 14 km/l na estrada.",
                "Familia Fiat",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}