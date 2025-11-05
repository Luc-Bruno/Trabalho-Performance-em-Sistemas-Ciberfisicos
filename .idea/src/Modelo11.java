public class Modelo11 {
    public static void main(String[] args) throws Exception {
        int[] quantidades = {10, 100, 500, 1000};
        final int iteracoesPorTarefa = 500000;
        for (int qtd : quantidades) {
            Thread[] threads = new Thread[qtd];
            long[] resultados = new long[qtd];
            long inicio = System.nanoTime();
            for (int i = 0; i < qtd; i++) {
                final int indice = i;
                threads[i] = new Thread(() -> {
                    long acumulador = 0;
                    for (int j = 0; j < iteracoesPorTarefa; j++) acumulador += j % 7;
                    resultados[indice] = acumulador;
                });
            }
            for (Thread t : threads) t.start();
            for (Thread t : threads) t.join();
            long fim = System.nanoTime();
            long tempoMs = (fim - inicio) / 1_000_000;
            System.out.println("modelo executado: 11; " + "threads Usuario= " + qtd + "; " + "tempo em Ms= " + tempoMs);
        }
    }
}
