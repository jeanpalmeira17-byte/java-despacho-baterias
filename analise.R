# Desenvolvido pelo professor Jean Palmeira.
# Compara a receita de um ciclo de compra e venda sob perdas energéticas.
cenarios <- expand.grid(compra = c(10, 20, 40), venda = c(50, 80), eficiencia = c(.8, .9, 1))
cenarios$margem <- with(cenarios, venda * eficiencia - compra)
print(cenarios[order(-cenarios$margem), ])
stopifnot(max(cenarios$margem) == 70)
