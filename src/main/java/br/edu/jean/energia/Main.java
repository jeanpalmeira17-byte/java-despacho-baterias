package br.edu.jean.energia;

/** Desenvolvido pelo professor Jean Palmeira. */
public final class Main {
    static long lucro(int[] precos, int capacidade, int potencia) {
        long[] melhor = new long[capacidade + 1];
        java.util.Arrays.fill(melhor, Long.MIN_VALUE);
        melhor[0] = 0;
        // Cada estado registra o maior saldo para um nível de carga.
        for (int preco : precos) {
            long[] proximo = new long[capacidade + 1];
            java.util.Arrays.fill(proximo, Long.MIN_VALUE);
            for (int carga = 0; carga <= capacidade; carga++) {
                if (melhor[carga] == Long.MIN_VALUE) continue;
                for (int destino = Math.max(0, carga - potencia);
                     destino <= Math.min(capacidade, carga + potencia); destino++) {
                    long saldo = melhor[carga] - (long) (destino - carga) * preco;
                    proximo[destino] = Math.max(proximo[destino], saldo);
                }
            }
            melhor = proximo;
        }
        return melhor[0];
    }
    public static void main(String[] args) {
        if (args.length == 1 && args[0].equals("--estudo")) { estudo(); return; }
        if (args.length != 0) throw new IllegalArgumentException("Use --estudo ou execute sem argumentos");
        long resultado = lucro(new int[]{10, 60, 20, 80}, 2, 1);
        if (resultado != 110) throw new AssertionError(resultado);
        System.out.println("Saldo ótimo em unidades monetárias: " + resultado);
    }

    record Plano(long lucro, int[] carga) {}
    static Plano otimizar(int[] preco, int capacidade, int potencia) {
        long[][] valor = new long[preco.length + 1][capacidade + 1];
        int[][] pai = new int[preco.length + 1][capacidade + 1];
        for (long[] linha : valor) java.util.Arrays.fill(linha, Long.MIN_VALUE);
        valor[0][0] = 0;
        for (int t = 0; t < preco.length; t++) {
            for (int atual = 0; atual <= capacidade; atual++) {
                if (valor[t][atual] == Long.MIN_VALUE) continue;
                for (int seguinte = Math.max(0, atual - potencia); seguinte <= Math.min(capacidade, atual + potencia); seguinte++) {
                    long candidato = valor[t][atual] + (long) (atual - seguinte) * preco[t];
                    if (candidato > valor[t + 1][seguinte]) {
                        valor[t + 1][seguinte] = candidato;
                        pai[t + 1][seguinte] = atual;
                    }
                }
            }
        }
        // Reconstitui as decisões ótimas a partir da condição de carga final zero.
        int[] carga = new int[preco.length + 1];
        for (int t = preco.length; t > 0; t--) carga[t - 1] = pai[t][carga[t]];
        return new Plano(valor[preco.length][0], carga);
    }
    static void estudo() {
        int[] precos = {18, 14, 13, 12, 15, 20, 31, 43, 56, 35, 30, 18, 14, 12, 10, 29, 46, 85, 94, 76, 48, 33, 27, 20};
        System.out.println("capacidade,potencia,lucro,perfil");
        for (int capacidade : new int[]{2, 4, 8, 16}) {
            for (int potencia : new int[]{1, 2, 4}) {
                Plano p = otimizar(precos, capacidade, potencia);
                long saldoRecalculado = 0;
                for (int t = 0; t < precos.length; t++) {
                    int delta = p.carga()[t+1] - p.carga()[t];
                    if (Math.abs(delta) > potencia || p.carga()[t+1] < 0 || p.carga()[t+1] > capacidade)
                        throw new AssertionError("Despacho inviável");
                    saldoRecalculado -= (long) delta * precos[t];
                }
                if (saldoRecalculado != p.lucro() || p.lucro() != lucro(precos, capacidade, potencia))
                    throw new AssertionError("Inconsistência na trajetória ótima");
                System.out.printf(java.util.Locale.ROOT,"%d,%d,%d,\"%s\"%n", capacidade,potencia,p.lucro(),java.util.Arrays.toString(p.carga()));
            }
        }
    }
}
