package abstractfactory;

/**
 * Interface que representa o produto abstrato do tipo SUV.
 *
 * Define o contrato que todos os SUVs concretos das montadoras
 * devem implementar dentro do padrão Abstract Factory.
 *
 * Padrão: Abstract Factory — Produto Abstrato (Abstract Product)
 */
public interface SUV {

    /**
     * Exibe informações e detalhes do veículo SUV.
     */
    void exibirDetalhesSUV();
}