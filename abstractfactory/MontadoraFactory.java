package abstractfactory;

/**
 * Interface abstrata que define a fábrica do padrão Abstract Factory.
 *
 * Declara os métodos de criação para cada família de produtos de veículos
 * (Sedan, Hatch e SUV). As fábricas concretas ({@link FiatFactory},
 * {@link VolksFactory}) implementam esta interface para produzir seus
 * próprios modelos de cada categoria.
 *
 * Padrão: Abstract Factory — Fábrica Abstrata (Abstract Factory)
 */
public interface MontadoraFactory {

    /**
     * Cria e retorna um veículo do tipo Sedan da montadora correspondente.
     *
     * @return Uma instância de {@link Sedan}.
     */
    Sedan criarSedan();

    /**
     * Cria e retorna um veículo do tipo Hatch da montadora correspondente.
     *
     * @return Uma instância de {@link Hatch}.
     */
    Hatch criarHatch();

    /**
     * Cria e retorna um veículo do tipo SUV da montadora correspondente.
     *
     * @return Uma instância de {@link SUV}.
     */
    SUV criarSUV();
}