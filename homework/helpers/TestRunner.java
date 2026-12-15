package homework.helpers;

import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;

public class TestRunner {
  private final String suiteName;
  private int passed = 0;
  private int failed = 0;

  public TestRunner(String suiteName) {
    this.suiteName = suiteName;
    System.out.println("\n=== " + suiteName + " ===");
  }

  public <T> void check(String name, Supplier<T> action, T expected) {
    try {
      T result = action.get();
      if (Objects.equals(result, expected)) {
        System.out.println((1 + passed + failed) + ") тест пройден:\t" + name);
        passed++;
      } else {
        System.out.println((1 + passed + failed) + ") тест провален:\t" + name + " | ждали: " + expected + ", получили: " + result);
        failed++;
      }
    } catch (Exception e) {
      System.out.println((1 + passed + failed) + ") тест провален:\t" + name + " | неожиданное исключение: " + e);
      failed++;
    }
  }

  public void checkThrows(String name, Runnable action, Class<? extends Exception> expectedEx) {
    try {
      action.run();
      System.out.println((1 + passed + failed) + ") тест провален:\t" + name + " | ожидалось исключение " + expectedEx.getSimpleName());
      failed++;
    } catch (Exception e) {
      if (expectedEx.isInstance(e)) {
        System.out.println((1 + passed + failed) + ") тест пройден:\t" + name + " -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        passed++;
      } else {
        System.out.println((1 + passed + failed) + ") тест провален:\t" + name + " | ждали " + expectedEx.getSimpleName() + ", а поймали " + e);
        failed++;
      }
    }
  }


  public static <T, R> long[] bench(int n, Function<T, R> func, T arg) {
    long[] res = new long[n];
    long startTime;
    int warmup = 10;
    for (int i = 0; i < n + warmup; i++) {
      startTime = System.nanoTime();
      func.apply(arg);
      long elapsed = System.nanoTime() - startTime;
      if (i >= warmup) {
        res[i - warmup] = elapsed;
      }
    }
    return res;
  }


  public static <T> long[] benchVoid(int n, java.util.function.Consumer<T> func, T arg) {
    long[] res = new long[n];
    long startTime;
    int warmup = 10;
    for (int i = 0; i < n + warmup; i++) {
      startTime = System.nanoTime();
      func.accept(arg);
      long elapsed = System.nanoTime() - startTime;
      if (i >= warmup) {
        res[i - warmup] = elapsed;
      }
    }
    return res;
  }

  public void summary() {
    System.out.println("\n" + suiteName + " — пройдено: " + passed + ", провалено: " + failed);
  }
}
