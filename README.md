# Calculadora de Medidas

Aplicação desktop simples em **Java + Swing** que converte um valor em **metros** para outras unidades de comprimento: milímetros, centímetros, metros e quilômetros.

## Funcionalidades

Você digita um número (em metros) e clica no botão da unidade desejada:

| Botão | Conversão | Fórmula |
| --- | --- | --- |
| **mm** | metros → milímetros | `valor × 1000` |
| **cm** | metros → centímetros | `valor × 100` |
| **m** | metros → metros | `valor` (sem alteração) |
| **KM** | metros → quilômetros | `valor ÷ 1000` |

Detalhes:

- O valor digitado é sempre considerado em **metros**.
- Aceita vírgula ou ponto como separador decimal (`2,5` e `2.5` funcionam).
- Se o campo estiver vazio ou tiver um valor inválido, mostra a mensagem "digite um número válido!".

### Exemplo

Entrada: `2,5`, clicando em **cm**:

```
2.5 m = 250.0 cm
```

## Tecnologias

- Java
- Swing (`JFrame`, `JLabel`, `JTextField`, `JButton`)
- Layout `GridBagLayout`

## Estrutura do projeto

```
src/
└── projeto2/
    └── CalculadoraMedidas.java
```

## Como executar

**Pré-requisito:** JDK instalado (Java 8 ou superior).

### Pelo terminal

```bash
# Compilar
javac -d out src/projeto2/CalculadoraMedidas.java

# Executar
java -cp out projeto2.CalculadoraMedidas
```

### Por uma IDE

Abra o projeto no Eclipse, IntelliJ ou NetBeans e execute a classe `CalculadoraMedidas`.

## Como usar

1. Digite o número em metros no campo de texto.
2. Clique no botão da unidade para a qual quer converter.
3. O resultado aparece embaixo dos botões.

## Autor

Projeto acadêmico desenvolvido por **SEU NOME**.
