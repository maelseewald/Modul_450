public class RabattTest {

    public static void main(String[] args) {
        double[][] faelle = {
            {0.05, 0}, {10000, 0}, {14999.95, 0},
            {15000, 5}, {17500, 5}, {20000, 5},
            {20000.05, 7}, {22000, 7}, {24999.95, 7},
            {25000, 8.5}, {30000, 8.5}, {100000, 8.5},
        };
        for (double[] f : faelle)
            System.out.println(f[0] + " -> " + (Rabatt.rabatt(f[0]) == f[1] ? "OK" : "FEHLER"));
    }
}
