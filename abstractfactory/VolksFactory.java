package abstractfactory;

/**
 * Fábrica concreta que representa a montadora Volkswagen no padrão Abstract Factory.
 *
 * Implementa {@link MontadoraFactory} e é responsável por criar os veículos
 * da família Volkswagen: {@link VolksVirtus} (Sedan), {@link VolksPolo} (Hatch)
 * e {@link VolksTCross} (SUV).
 *
 * Padrão: Abstract Factory — Fábrica Concreta (Concrete Factory)
 */
public class VolksFactory implements MontadoraFactory {

    /**
     * Cria e retorna o Sedan da família Volkswagen: o modelo Virtus.
     *
     * @return Uma nova instância de {@link VolksVirtus}.
     */
    @Override
    public Sedan criarSedan() {
        return new VolksVirtus();
    }

    /**
     * Cria e retorna o Hatch da família Volkswagen: o modelo Polo.
     *
     * @return Uma nova instância de {@link VolksPolo}.
     */
    @Override
    public Hatch criarHatch() {
        return new VolksPolo();
    }

    /**
     * Cria e retorna o SUV da família Volkswagen: o modelo T-Cross.
     *
     * @return Uma nova instância de {@link VolksTCross}.
     */
    @Override
    public SUV criarSUV() {
        return new VolksTCross();
    }
}
