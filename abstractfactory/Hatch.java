package abstractfactory;

/**
 * Interface que representa o produto abstrato do tipo Hatch.
 *
 * Define o contrato que todos os hatches concretos das montadoras
 * devem implementar dentro do padrão Abstract Factory.
 *
 * Padrão: Abstract Factory — Produto Abstrato (Abstract Product)
 */
public interface Hatch {

    /**
     * Exibe informações sobre o consumo de combustível do veículo Hatch.
     */
    void exibirConsumo();
}