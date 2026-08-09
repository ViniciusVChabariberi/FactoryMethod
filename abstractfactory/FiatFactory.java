package abstractfactory;

/**
 * Fábrica concreta que representa a montadora Fiat no padrão Abstract Factory.
 *
 * Implementa {@link MontadoraFactory} e é responsável por criar os veículos
 * da família Fiat: {@link FiatCronos} (Sedan), {@link FiatArgo} (Hatch)
 * e {@link FiatPulse} (SUV).
 *
 * Padrão: Abstract Factory — Fábrica Concreta (Concrete Factory)
 */
public class FiatFactory implements MontadoraFactory {

    /**
     * Cria e retorna o Sedan da família Fiat: o modelo Cronos.
     *
     * @return Uma nova instância de {@link FiatCronos}.
     */
    @Override
    public Sedan criarSedan() {
        return new FiatCronos();
    }

    /**
     * Cria e retorna o Hatch da família Fiat: o modelo Argo.
     *
     * @return Uma nova instância de {@link FiatArgo}.
     */
    @Override
    public Hatch criarHatch() {
        return new FiatArgo();
    }

    /**
     * Cria e retorna o SUV da família Fiat: o modelo Pulse.
     *
     * @return Uma nova instância de {@link FiatPulse}.
     */
    @Override
    public SUV criarSUV() {
        return new FiatPulse();
    }
}
