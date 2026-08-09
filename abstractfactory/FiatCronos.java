package abstractfactory;

import javax.swing.JOptionPane;

/**
 * Produto concreto que representa o Fiat Cronos, um veículo do tipo Sedan.
 *
 * Implementa a interface {@link Sedan} e é instanciado pela {@link FiatFactory},
 * fazendo parte da família de produtos Fiat no padrão Abstract Factory.
 *
 * Padrão: Abstract Factory — Produto Concreto (Concrete Product)
 */
public class FiatCronos implements Sedan {

    /**
     * Exibe uma caixa de diálogo com informações sobre o porta-malas do Fiat Cronos.
     */
    @Override
    public void exibirPortaMalas() {
        JOptionPane.showMessageDialog(
                null,
                "O Fiat Cronos possui um porta-malas de 525 litros.",
                "Familia Fiat",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}