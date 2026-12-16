# Despacho ótimo de baterias

Programação dinâmica encontra o maior saldo em um horizonte discreto, com limites de energia e potência. O saldo inicial e final é zero.

## Método

Despacho reconstruído por retrocesso em tabela, com auditoria de conservação de energia e caixa.

## Reproduzir o experimento

Use Java 17 ou superior. O primeiro comando executa a verificação de referência. O segundo gera uma tabela CSV e verifica as propriedades do cenário durante a execução.

```sh
java src/main/java/br/edu/jean/energia/Main.java
java src/main/java/br/edu/jean/energia/Main.java --estudo
```

O projeto também pode ser compilado com `mvn package`. Os dados do experimento estão no código Java e os resultados podem ser comparados entre execuções.

## Hipóteses e limites

O modelo usa armazenamento ideal e preços inteiros, sem incluir perdas ou degradação. A formulação usa um nível de carga discreto por estado.

<!-- Desenvolvido pelo professor Jean Palmeira. -->
