// https://github.com/dmvdavydov/CompPract_1bach/issues/8
package homework;

import homework.helpers.TestRunner;
import java.util.Arrays;
import java.util.Random;

public class task_21_10_26 {
  public static void insertionSort(int[] A) {
    int n = A.length;
    // for j <- 2 to length[A] 
    for (int j = 1; j < n; j++) {
      int key = A[j];
      // Вставка A[j] в отсортированную последовательность A[0..j-1]
      int i = j - 1;
      while (i >= 0 && A[i] > key) {
        A[i + 1] = A[i];
        i = i - 1;
      }
      A[i + 1] = key;
    }
  }


  public static void mergeSort(int[] A) {
    if (A == null || A.length < 2) return;
    int[] temp = new int[A.length];
    mergeSort(A, temp, 0, A.length - 1);
  }

  // Перегрузка для бенчмарка
  public static void mergeSort(int[] A, int[] temp) {
    if (A == null || A.length < 2) return;
    if (temp.length < A.length) {
      temp = new int[A.length];
    }
    mergeSort(A, temp, 0, A.length - 1);
  }

  private static void mergeSort(int[] A, int[] temp, int left, int right) {
    if (left >= right) return;
    int mid = left + (right - left) / 2;
    mergeSort(A, temp, left, mid);
    mergeSort(A, temp, mid + 1, right);
    merge(A, temp, left, mid, right);
  }

  private static void merge(int[] A, int[] temp, int left, int mid, int right) {
    int i = left;
    int j = mid + 1;
    int k = left;

    while (i <= mid && j <= right) {
      if (A[i] <= A[j]) {
        temp[k++] = A[i++];
      } else {
        temp[k++] = A[j++];
      }
    }
    while (i <= mid) {
      temp[k++] = A[i++];
    }
    while (j <= right) {
      temp[k++] = A[j++];
    }

    System.arraycopy(temp, left, A, left, right - left + 1);
  }

  
  
  public static int[] countPlot(int[] A) {
    int[] B = new int[10];
    for (int value : A) {
      if (value >= 0 && value <= 9) {
        B[value]++;
      }
    }
    return B;
  }

  // Восстановление отсортированного массива по B
  public static int[] countSort(int[] A) {
    int[] B = countPlot(A);
    int[] sorted = new int[A.length];
    int idx = 0;
    for (int digit = 0; digit < 10; digit++) {
      for (int c = 0; c < B[digit]; c++) {
        sorted[idx++] = digit;
      }
    }
    return sorted;
  }

  
  
  private static int[] randomArray(int n, Random rnd) {
    int[] arr = new int[n];
    for (int i = 0; i < n; i++) {
      arr[i] = rnd.nextInt(10);
    }
    return arr;
  }

  // Сколько повторов делать для данного n, чтобы не ждать часами
  private static int getRepeats(int n) {
    if (n <= 1_000) return 100;
    if (n == 10_000) return 20;
    if (n == 100_000) return 3;
    return 1; // для 1_000_000
  }

  // Максимальное время (в нс) на один алгоритм для данного n
  private static long getMaxTimeNs(int n) {
    return (n >= 100_000) ? 10_000_000_000L : Long.MAX_VALUE; // 10 сек лимит для больших n
  }

  public static void runBenchmark() {
    int[] sizes = {10, 100, 1_000, 10_000, 100_000, 1_000_000};
    Random rnd = new Random(67);

    // Прогрев
    int[] warm = randomArray(1_000, rnd);
    for (int i = 0; i < 20; i++) {
      insertionSort(Arrays.copyOf(warm, warm.length));
      mergeSort(Arrays.copyOf(warm, warm.length));
      countSort(warm);
    }

    System.out.println("\n=== Сравнение скорости (среднее время, мс) ===");
    System.out.printf("%-10s | %-10s | %-15s | %-15s | %-15s%n",
        "n", "повторов", "insertionSort", "mergeSort", "countSort");
    System.out.println("--------------------------------------------------------------------------");

    for (int n : sizes) {
      int[] base = randomArray(n, rnd);
      int plannedRepeats = getRepeats(n);
      long maxTimeNs = getMaxTimeNs(n);

      System.out.printf("Запуск для n = %d (план повторов: %d)...%n", n, plannedRepeats);

      long insertTotalNs = 0;
      int insertDone = 0;
      long mergeTotalNs = 0;
      int mergeDone = 0;
      long countTotalNs = 0;
      int countDone = 0;

      int[] tempBuffer = new int[n];

      for (int r = 0; r < plannedRepeats; r++) {
        // 1. insertionSort
        if (insertDone == 0 || insertTotalNs < maxTimeNs) {
          int[] copy1 = Arrays.copyOf(base, n);
          long t1 = System.nanoTime();
          insertionSort(copy1);
          long dt1 = System.nanoTime() - t1;
          insertTotalNs += dt1;
          insertDone++;
        }

        // 2. mergeSort (с переиспользованием tempBuffer)
        if (mergeDone == 0 || mergeTotalNs < maxTimeNs) {
          int[] copy2 = Arrays.copyOf(base, n);
          long t2 = System.nanoTime();
          mergeSort(copy2, tempBuffer);
          long dt2 = System.nanoTime() - t2;
          mergeTotalNs += dt2;
          mergeDone++;
        }

        // 3. countSort (полная сортировка: countPlot + восстановление)
        if (countDone == 0 || countTotalNs < maxTimeNs) {
          long t3 = System.nanoTime();
          int[] sorted = countSort(base);
          long dt3 = System.nanoTime() - t3;
          countTotalNs += dt3;
          countDone++;
        }

        // Если все алгоритмы уже упёрлись в лимит — выходим досрочно
        if (insertTotalNs >= maxTimeNs &&
            mergeTotalNs >= maxTimeNs &&
            countTotalNs >= maxTimeNs) {
          break;
        }
      }

      double insertAvgMs = (insertTotalNs / 1_000_000.0) / insertDone;
      double mergeAvgMs = (mergeTotalNs / 1_000_000.0) / mergeDone;
      double countAvgMs = (countTotalNs / 1_000_000.0) / countDone;

      System.out.printf("%-10d | %-10s | %-15.4f | %-15.4f | %-15.4f%n",
          n,
          insertDone + "/" + mergeDone + "/" + countDone,
          insertAvgMs,
          mergeAvgMs,
          countAvgMs);
    }
  }

  public static void main(String[] args) {
    TestRunner runner = new TestRunner("алгоритмы сортировки");

    runner.check("insertionSort [5,2,9,1,5,6]",
        () -> {
          int[] a = {5, 2, 9, 1, 5, 6};
          insertionSort(a);
          return Arrays.toString(a);
        },
        "[1, 2, 5, 5, 6, 9]");

    runner.check("mergeSort [5,2,9,1,5,6]",
        () -> {
          int[] a = {5, 2, 9, 1, 5, 6};
          mergeSort(a);
          return Arrays.toString(a);
        },
        "[1, 2, 5, 5, 6, 9]");

    runner.check("countPlot [0,1,1,2,9,9,9]",
        () -> {
          int[] a = {0, 1, 1, 2, 9, 9, 9};
          return Arrays.toString(countPlot(a));
        },
        "[1, 2, 1, 0, 0, 0, 0, 0, 0, 3]");

    runner.check("countSort [0,1,1,2,9,9,9]",
        () -> Arrays.toString(countSort(new int[]{0, 1, 1, 2, 9, 9, 9})),
        "[0, 1, 1, 2, 9, 9, 9]");

    runner.summary();

    runBenchmark();
  }
}