# Calculadora em Java

Aplicação desktop em Java (Swing) para operações matemáticas básicas, com interface gráfica, operações encadeadas, formatação de resultado e tratamento de erros de cálculo.

## Funcionalidades

- Interface gráfica com Swing
- Soma, subtração, multiplicação e divisão
- Operações encadeadas (ex.: `2 + 3 * 4` executa em sequência conforme a entrada)
- Botões `C`, `CE`, backspace (`←`), troca de sinal (`±`), porcentagem (`%`) e decimal
- Tratamento de divisão por zero e resultados inválidos (`Erro` na interface)

## Estrutura do projeto

```text
src/
  Calculadora.java        # ponto de entrada (inicia a GUI)
  operacoes/Operacoes.java
  ui/CalculadoraGUI.java
  ui/Menu.java            # menu de console (alternativo/legado)
```

## Requisitos

- JDK instalado (recomendado: 17+; desenvolvido com OpenJDK 26)

## Como compilar e executar

No diretório `src`:

```bash
javac operacoes/Operacoes.java ui/CalculadoraGUI.java ui/Menu.java Calculadora.java
java Calculadora
```

Alternativamente, a partir da raiz do projeto:

```bash
javac -d out src/operacoes/Operacoes.java src/ui/CalculadoraGUI.java src/ui/Menu.java src/Calculadora.java
java -cp out Calculadora
```

## Possíveis melhorias futuras

- Histórico de cálculos
- Suporte a teclado na interface gráfica
- Testes automatizados para `Operacoes`

## Autor

Nycolas Araújo Lopes Caetano
