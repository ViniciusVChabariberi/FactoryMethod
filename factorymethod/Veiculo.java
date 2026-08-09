package factorymethod;

/**
 * Interface que representa o produto do padrão Factory Method.
 *
 * Define o contrato que todos os veículos concretos devem seguir,
 * garantindo que qualquer objeto criado pela fábrica possua o
 * método de exibição de detalhes.
 *
 * Padrão: Factory Method — Produto (Product)
 */
public interface Veiculo {

    /**
     * Exibe as informações e características do veículo ao usuário.
     */
    void exibirDetalhes();
}