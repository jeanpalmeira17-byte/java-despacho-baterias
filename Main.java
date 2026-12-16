// Desenvolvido pelo professor Jean Palmeira.
public class Main {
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
        long resultado = lucro(new int[]{10, 60, 20, 80}, 2, 1);
        if (resultado != 110) throw new AssertionError(resultado);
        System.out.println("Saldo ótimo em unidades monetárias: " + resultado);
    }
}
