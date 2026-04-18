import java.util.HashMap;
import java.util.Map;

public class EscadaMemoization {

    private static Map<Integer, Long> memo = new HashMap<>();

    public static long contarManeiras(int n) {

        if (n == 0) return 1;
        if (n < 0) return 0;

        if (memo.containsKey(n)) {
            return memo.get(n);
        }

        long resultado = contarManeiras(n - 1)
                + contarManeiras(n - 2);

        memo.put(n, resultado);
        return resultado;
    }

    public static void main(String[] args) {
        int n = 6;
        memo.clear();
        System.out.println("Maneiras para " + n
                + " degraus: " + contarManeiras(n));

    }
}