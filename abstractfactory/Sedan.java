package abstractfactory;

/**
 * Interface que representa o produto abstrato do tipo Sedan.
 *
 * Define o contrato que todos os sedans concretos das montadoras
 * devem implementar dentro do padrão Abstract Factory.
 *
 * Padrão: Abstract Factory — Produto Abstrato (Abstract Product)
 */
public interface Sedan {

    /**
     * Exibe informações sobre o porta-malas do veículo Sedan.
     */
    void exibirPortaMalas();
}