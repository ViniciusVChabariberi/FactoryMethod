package factorymethod;

/**
 * Fábrica responsável por criar instâncias de {@link Veiculo}.
 *
 * Aplica o padrão Factory Method: centraliza a lógica de criação de objetos,
 * permitindo que o código cliente trabalhe com a interface {@link Veiculo}
 * sem precisar conhecer as classes concretas ({@link Carro}, {@link Moto}).
 *
 * Padrão: Factory Method — Criador (Creator)
 */
public class VeiculoFactory {

    /**
     * Cria e retorna um veículo de acordo com o tipo informado.
     *
     * @param tipo String indicando o tipo do veículo ("CARRO" ou "MOTO").
     *             A comparação é feita sem diferenciação de maiúsculas/minúsculas.
     * @return Uma instância de {@link Veiculo} correspondente ao tipo solicitado,
     *         ou {@code null} se o parâmetro for nulo.
     * @throws IllegalArgumentException se o tipo informado não for reconhecido.
     */
    public static Veiculo criarVeiculo(String tipo) {
        // Retorna null se nenhum tipo for informado
        if (tipo == null) {
            return null;
        }

        // Cria o produto concreto com base no tipo solicitado
        if (tipo.equalsIgnoreCase("CARRO")) {
            return new Carro();
        } else if (tipo.equalsIgnoreCase("MOTO")) {
            return new Moto();
        }

        // Lança exceção para tipos não reconhecidos
        throw new IllegalArgumentException("Tipo de veiculo invalido: " + tipo);
    }
}