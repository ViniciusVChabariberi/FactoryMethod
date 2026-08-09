# Atividade de Padrões de Projeto: Factory Method e Abstract Factory

**Dupla de Alunos:**
- Victor Hugo Navarro Taveira
- Vinicius Valero Chabariberi

---

## Sobre o Projeto

Este projeto foi desenvolvido em **Java com interface Swing** para demonstrar a aplicação prática de dois Padrões de Criação (Creational Patterns):

1. **Factory Method (Parte 1):** Criação isolada de `Carro` e `Moto` através da `VeiculoFactory`, sem usar `new` diretamente no cliente.
2. **Abstract Factory (Partes 2 e 3):** Criação de famílias de veículos (`Sedan`, `Hatch` e `SUV`) agrupadas por montadoras (`Fiat` e `Volkswagen`). A Parte 3 simula a expansão da arquitetura com a adição do tipo SUV (`FiatPulse` e `VolksTCross`).

O código-fonte está devidamente **organizado, comentado** e separado nos pacotes `factorymethod` e `abstractfactory`.

---

## Diagrama de Classes UML — Factory Method (Parte 1)

```mermaid
classDiagram
    direction TB

    namespace Cliente {
        class Main {
            +main(args: String[]) void
        }
    }

    namespace Fabrica {
        class VeiculoFactory {
            +criarVeiculo(tipo: String) Veiculo
        }
    }

    namespace Produtos {
        class Veiculo {
            <<interface>>
            +exibirDetalhes() void
        }
        class Carro {
            +exibirDetalhes() void
        }
        class Moto {
            +exibirDetalhes() void
        }
    }

    Main ..> VeiculoFactory : usa
    Main ..> Veiculo : usa
    VeiculoFactory ..> Carro : cria
    VeiculoFactory ..> Moto : cria
    Veiculo <|.. Carro
    Veiculo <|.. Moto
```

---

## Diagrama de Classes UML — Abstract Factory (Partes 2 e 3)

O diagrama abaixo ilustra a relação entre a `MontadoraFactory`, suas implementações concretas e os Produtos finais.

```mermaid
classDiagram
    direction TB

    %% ── Interfaces ───────────────────────────────────────────────────────
    namespace Interfaces {
        class MontadoraFactory {
            <<interface>>
            +criarSedan() Sedan
            +criarHatch() Hatch
            +criarSUV() SUV
        }
        class Sedan {
            <<interface>>
            +exibirPortaMalas() void
        }
        class Hatch {
            <<interface>>
            +exibirConsumo() void
        }
        class SUV {
            <<interface>>
            +exibirDetalhesSUV() void
        }
    }

    %% ── Família Fiat (fábrica + produtos) ────────────────────────────────
    namespace FamiliaFiat {
        class FiatFactory {
            +criarSedan() Sedan
            +criarHatch() Hatch
            +criarSUV() SUV
        }
        class FiatCronos {
            +exibirPortaMalas() void
        }
        class FiatArgo {
            +exibirConsumo() void
        }
        class FiatPulse {
            +exibirDetalhesSUV() void
        }
    }

    %% ── Família Volkswagen (fábrica + produtos) ───────────────────────────
    namespace FamiliaVolks {
        class VolksFactory {
            +criarSedan() Sedan
            +criarHatch() Hatch
            +criarSUV() SUV
        }
        class VolksVirtus {
            +exibirPortaMalas() void
        }
        class VolksPolo {
            +exibirConsumo() void
        }
        class VolksTCross {
            +exibirDetalhesSUV() void
        }
    }

    %% Herança das fábricas
    MontadoraFactory <|.. FiatFactory
    MontadoraFactory <|.. VolksFactory

    %% Herança dos produtos
    Sedan <|.. FiatCronos
    Sedan <|.. VolksVirtus
    Hatch <|.. FiatArgo
    Hatch <|.. VolksPolo
    SUV   <|.. FiatPulse
    SUV   <|.. VolksTCross

    %% Criação (factory → seus produtos, dentro da mesma família)
    FiatFactory  ..> FiatCronos  : cria
    FiatFactory  ..> FiatArgo    : cria
    FiatFactory  ..> FiatPulse   : cria
    VolksFactory ..> VolksVirtus : cria
    VolksFactory ..> VolksPolo   : cria
    VolksFactory ..> VolksTCross : cria
```

---

## Estrutura do Projeto

```
FactoryMethod/
├── Main.java                         # Classe principal com interface Swing
├── factorymethod/                    # Pacote — Parte 1: Factory Method
│   ├── Veiculo.java                  # Interface do produto
│   ├── Carro.java                    # Produto concreto
│   ├── Moto.java                     # Produto concreto
│   └── VeiculoFactory.java           # A fábrica
└── abstractfactory/                  # Pacote — Partes 2 e 3: Abstract Factory
    ├── MontadoraFactory.java         # Interface Abstract Factory
    ├── Sedan.java                    # Produto abstrato
    ├── Hatch.java                    # Produto abstrato
    ├── SUV.java                      # Produto abstrato (Parte 3)
    ├── FiatFactory.java              # Fábrica concreta Fiat
    ├── VolksFactory.java             # Fábrica concreta Volkswagen
    ├── FiatCronos.java               # Produto concreto (Sedan - Fiat)
    ├── FiatArgo.java                 # Produto concreto (Hatch - Fiat)
    ├── FiatPulse.java                # Produto concreto (SUV - Fiat)
    ├── VolksVirtus.java              # Produto concreto (Sedan - VW)
    ├── VolksPolo.java                # Produto concreto (Hatch - VW)
    └── VolksTCross.java              # Produto concreto (SUV - VW)
```

---

## Como Executar

1. Certifique-se de ter o **JDK** instalado (versão 8 ou superior).
2. Compile todos os arquivos a partir da raiz do projeto:
   ```bash
   javac -d . factorymethod/*.java abstractfactory/*.java Main.java
   ```
3. Execute a aplicação:
   ```bash
   java Main
   ```