package production.stats;

import production.config.ModelConfig;
import java.util.Locale;

public class SimulationResult {
    public final ModelConfig cfg;
    public double observationTime;

    public double avgWait;
    public double avgTotalTime;
    public double[] utilization = new double[6];

    public double[] avgWaitWs = new double[6];
    public double[] avgQueue = new double[6];
    public int[] maxQueue = new int[6];

    public long[] completed = new long[4];
    public double[] avgWaitByType = new double[4];
    public double[] avgTotalTimeByType = new double[4];

    public double avgInSystem;
    public int maxInSystem;

    public double[][] avgWaitTypeWs = new double[4][6];
    public long[] arrived = new long[4];
    public double[] throughput = new double[4];
    public double maxInBuffer;
    public double avgInBuffer;
    public long refusals;
    public long[] refusalsWs = new long[6];


    public SimulationResult(ModelConfig cfg) { this.cfg = cfg; }

    public String toTable() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(Locale.US, "Результати: N = %d, T_mod = %.0f год, T_w = %.0f год, T_obs = %.0f год%n",
                cfg.queuePlaces(), cfg.timeModeling(), cfg.warmUp(), observationTime));
        sb.append(String.format(Locale.US, "  (2.1)  Середній час очікування W            = %.3f год%n", avgWait));
        sb.append(String.format(Locale.US, "  (2.2)  Середній час виконання T_sys         = %.3f год%n", avgTotalTime));
        sb.append("  РМ   (2.3) U_m   ρ_m теор.  (2.4) W^(m), год  (2.5) L̄_m  (2.6) L_max\n");
        for (int m = 1; m <= ModelConfig.WORKSTATIONS; m++) {
            sb.append(String.format(Locale.US, "  %d    %.3f       %.3f      %8.3f          %7.2f     %5d%n",
                    m, utilization[m], cfg.theoreticalLoad(m), avgWaitWs[m], avgQueue[m], maxQueue[m]));
        }
        sb.append("  Тип  (2.7) D_k  надійшло  D_k/T_obs  λ_k   (2.8) W_k, год  (2.9) T_k, год\n");
        for (int k = 1; k <= ModelConfig.TYPES; k++) {
            sb.append(String.format(Locale.US, "  %d    %6d     %6d    %.3f     %.2f   %8.3f        %8.3f%n",
                    k, completed[k], arrived[k], throughput[k], cfg.lambda(k), avgWaitByType[k], avgTotalTimeByType[k]));
        }
        sb.append(String.format(Locale.US, "  (2.10) Середня кількість завдань у системі = %.2f%n", avgInSystem));
        sb.append(String.format(Locale.US, "  (2.11) Максимальна кількість у системі    = %d%n", maxInSystem));
        sb.append("  Перевірка FIFO — очікування W_k,m за типами на кожному РМ, год:\n");
        for (int m = 1; m <= ModelConfig.WORKSTATIONS; m++) {
            sb.append("    РМ").append(m).append(':');
            for (int k = 1; k <= ModelConfig.TYPES; k++) {
                if (cfg.tauAt(k, m) > 0) sb.append(String.format(Locale.US, "  тип %d = %.3f", k, avgWaitTypeWs[k][m]));
            }
            sb.append('\n');
        }
        sb.append(String.format(Locale.US, "  Контроль N: відмов = %d, максимум у P_in = %.0f%n", refusals, maxInBuffer));
        return sb.toString();
    }
}