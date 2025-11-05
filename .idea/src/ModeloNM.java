import java.util.concurrent.*;
import java.util.*;

public class ModeloNM {
    public static void main(String[] args) throws Exception {
        int[] quantidades = {10, 100, 500, 1000};
        int m = Math.max(1, Runtime.getRuntime().availableProcessors());
        int iteracoesPorTarefa = 500000;
        if (args.length >= 1) m = Integer.parseInt(args[0]);
        if (args.length >= 2) iteracoesPorTarefa = Integer.parseInt(args[1]);
        for (int qtd : quantidades) {
            ExecutorService pool = Executors.newFixedThreadPool(m);
            List<Future<Long>> futuros = new ArrayList<>();
            long inicio = System.nanoTime();
            for (int i = 0; i < qtd; i++) {
                int iter = iteracoesPorTarefa;
                futuros.add(pool.submit(() -> {
                    long acumulador = 0;
                    for (int j = 0; j < iter; j++) acumulador += j % 7;
                    return acumulador;
                }));
            }
            for (Future<Long> f : futuros) f.get();
            pool.shutdown();
            pool.awaitTermination(1, TimeUnit.MINUTES);
            long fim = System.nanoTime();
            long tempoMs = (fim - inicio) / 1_000_000;
            System.out.println("modelo utilizado: NM ;" + "M= " + m + ";" + "threads Usuario= " + qtd + "; " + "tempo em ms= " + tempoMs);
        }
    }
}
