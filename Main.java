import factorymethod.Veiculo;
import factorymethod.VeiculoFactory;
import abstractfactory.MontadoraFactory;
import abstractfactory.FiatFactory;
import abstractfactory.VolksFactory;
import abstractfactory.Sedan;
import abstractfactory.Hatch;
import abstractfactory.SUV;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        String[] opcoes = {"1. Testar Factory Method (Carro/Moto)", "2. Testar Abstract Factory (Fiat/VW)", "3. Sair"};

        while (true) {
            String escolha = (String) JOptionPane.showInputDialog(null,
                    "Escolha uma opcao para testar os Padroes de Projeto:",
                    "Atividade de Padroes de Criacao",
                    JOptionPane.QUESTION_MESSAGE, null, opcoes, opcoes[0]);

            if (escolha == null || escolha.equals(opcoes[2])) {
                JOptionPane.showMessageDialog(null, "Encerrando a aplicacao. Ate logo!");
                break;
            }

            if (escolha.equals(opcoes[0])) {
                String[] tipos = {"CARRO", "MOTO"};
                String tipoEscolhido = (String) JOptionPane.showInputDialog(null,
                        "Qual veiculo deseja criar?",
                        "Factory Method",
                        JOptionPane.QUESTION_MESSAGE, null, tipos, tipos[0]);

                if (tipoEscolhido != null) {
                    Veiculo veiculo = VeiculoFactory.criarVeiculo(tipoEscolhido);
                    veiculo.exibirDetalhes();
                }

            } else if (escolha.equals(opcoes[1])) {
                String[] montadoras = {"Fiat", "Volkswagen"};
                String montadoraEscolhida = (String) JOptionPane.showInputDialog(null,
                        "Escolha a montadora:",
                        "Abstract Factory",
                        JOptionPane.QUESTION_MESSAGE, null, montadoras, montadoras[0]);

                if (montadoraEscolhida != null) {
                    MontadoraFactory montadoraFactory = montadoraEscolhida.equals("Fiat")
                            ? new FiatFactory()
                            : new VolksFactory();

                    String[] modelos = {"Sedan", "Hatch", "SUV"};
                    String modeloEscolhido = (String) JOptionPane.showInputDialog(null,
                            "Qual modelo deseja instanciar?",
                            "Abstract Factory",
                            JOptionPane.QUESTION_MESSAGE, null, modelos, modelos[0]);

                    if (modeloEscolhido != null) {
                        switch (modeloEscolhido) {
                            case "Sedan":
                                Sedan sedan = montadoraFactory.criarSedan();
                                sedan.exibirPortaMalas();
                                break;
                            case "Hatch":
                                Hatch hatch = montadoraFactory.criarHatch();
                                hatch.exibirConsumo();
                                break;
                            case "SUV":
                                SUV suv = montadoraFactory.criarSUV();
                                suv.exibirDetalhesSUV();
                                break;
                        }
                    }
                }
            }
        }
    }
}