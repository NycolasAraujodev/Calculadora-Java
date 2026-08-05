# Calculadora em Java

Aplicação de linha de comando em Java para operações matemáticas básicas (soma, subtração, multiplicação e divisão), com tratamento de divisão por zero e loop para múltiplos cálculos.

## Funcionalidades

- Soma, subtração, multiplicação e divisão
- Proteção contra divisão por zero (sem interromper o programa)
- Loop de execução: repete cálculos até o usuário optar por sair
- Validação de operação inválida

## Como compilar e rodar

```bash
javac Calculadora.java
java Calculadora
```

## Uso

1. Digite o primeiro número
2. Digite o segundo número
3. Escolha a operação: `+` `-` `*` `/` ou `s` para sair
4. O resultado é exibido e o menu se repete

## Tecnologias

- Java (OpenJDK 26)
- Switch expressions para o menu de operações
- Métodos separados por operação, desacoplados da leitura de entrada

## Possíveis melhorias futuras

- Interface gráfica com Swing
- Histórico de cálculos

## Autor

Nycolas Araújo Lopes Caetano
