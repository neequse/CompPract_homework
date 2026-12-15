// https://github.com/dmvdavydov/CompPract_1bach/issues/9
package homework;

import homework.helpers.TestRunner;
import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class task_28_10_26 {

  private static final int INSERTION_THRESHOLD = 32;

  private static void swap(int[] A, int i, int j) {
    int tmp = A[i];
    A[i] = A[j];
    A[j] = tmp;
  }

  public static int parse(int[] A, int p, int r) {
    int x = A[r];
    int i = p - 1;
    for (int j = p; j <= r - 1; j++) {
      if (A[j] <= x) {
        i++;
        swap(A, i, j);
      }
    }
    swap(A, i + 1, r);
    return i + 1;
  }

  public static int randomParse(int[] A, int p, int r) {
    int i = ThreadLocalRandom.current().nextInt(p, r + 1);
    swap(A, r, i);
    return parse(A, p, r);
  }

  public static void quicksort(int[] A) {
    if (A == null || A.length < 2) return;
    randomQuicksort(A, 0, A.length - 1);
  }

  public static void quicksort(int[] A, int p, int r) {
    if (p < r) {
      int q = parse(A, p, r);
      quicksort(A, p, q - 1);
      quicksort(A, q + 1, r);
    }
  }

  public static void randomQuicksort(int[] A, int p, int r) {
    if (p < r) {
      int q = randomParse(A, p, r);
      randomQuicksort(A, p, q - 1);
      randomQuicksort(A, q + 1, r);
    }
  }

  // i задаётся в 1-индексации: 1 <= i <= A.length
  public static int quickselect(int[] A, int i) {
    if (A == null || i < 1 || i > A.length) {
      throw new IllegalArgumentException("Некорректный индекс статистики: " + i);
    }
    return randomSelect(A, 0, A.length - 1, i);
  }

  public static int randomSelect(int[] A, int p, int r, int i) {
    if (p == r) {
      return A[p];
    }
    int q = randomParse(A, p, r);
    int k = q - p + 1;
    if (i == k) {
      return A[q];
    } else if (i < k) {
      return randomSelect(A, p, q - 1, i);
    } else {
      return randomSelect(A, q + 1, r, i - k);
    }
  }

  public static void hybridMergeSort(int[] A) {
    if (A == null || A.length < 2) return;
    int[] temp = new int[A.length];
    hybridMergeSort(A, temp, 0, A.length - 1);
  }

  private static void hybridMergeSort(int[] A, int[] temp, int left, int right) {
    if (right - left + 1 <= INSERTION_THRESHOLD) {
      insertionSortRange(A, left, right);
      return;
    }
    int mid = left + (right - left) / 2;
    hybridMergeSort(A, temp, left, mid);
    hybridMergeSort(A, temp, mid + 1, right);
    merge(A, temp, left, mid, right);
  }

  private static void insertionSortRange(int[] A, int left, int right) {
    for (int j = left + 1; j <= right; j++) {
      int key = A[j];
      int i = j - 1;
      while (i >= left && A[i] > key) {
        A[i + 1] = A[i];
        i--;
      }
      A[i + 1] = key;
    }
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

  private static int[] randomArray(int n, Random rnd) {
    int[] arr = new int[n];
    for (int i = 0; i < n; i++) {
      arr[i] = rnd.nextInt(1_000_000);
    }
    return arr;
  }

  public static void runBenchmarks() {
    int[] sizes = {10, 100, 1_000, 10_000, 100_000, 1_000_000};
    Random rnd = new Random(42);

    // Прогрев JIT
    int[] warm = randomArray(2_000, rnd);
    for (int i = 0; i < 30; i++) {
      quicksort(Arrays.copyOf(warm, warm.length));
      quickselect(Arrays.copyOf(warm, warm.length), warm.length / 2);
      task_21_10_26.mergeSort(Arrays.copyOf(warm, warm.length));
      hybridMergeSort(Arrays.copyOf(warm, warm.length));
    }

    System.out.println("\n=== Поиск медианы: quickselect vs quicksort (среднее время, мс) ===");
    System.out.printf("%-10s | %-18s | %-18s%n", "n", "quickselect", "quicksort + [n/2]");
    System.out.println("----------------------------------------------------");

    for (int n : sizes) {
      int[] base = randomArray(n, rnd);
      int repeats = (n <= 10_000) ? 100 : 30;
      int medianOrder = Math.max(1, n / 2);
      int medianIdx = medianOrder - 1;

      long qsSelectTotal = 0;
      long qsSortTotal = 0;

      for (int r = 0; r < repeats; r++) {
        int[] copy1 = Arrays.copyOf(base, n);
        long t1 = System.nanoTime();
        int m1 = quickselect(copy1, medianOrder);
        qsSelectTotal += System.nanoTime() - t1;

        int[] copy2 = Arrays.copyOf(base, n);
        long t2 = System.nanoTime();
        quicksort(copy2);
        int m2 = copy2[medianIdx];
        qsSortTotal += System.nanoTime() - t2;

        if (m1 != m2) {
          throw new AssertionError("Медианы не совпали: " + m1 + " vs " + m2);
        }
      }

      System.out.printf("%-10d | %-18.4f | %-18.4f%n",
          n,
          (qsSelectTotal / 1_000_000.0) / repeats,
          (qsSortTotal / 1_000_000.0) / repeats);
    }

    System.out.println("\n=== Сортировка: mergeSort vs hybridMergeSort (среднее время, мс) ===");
    System.out.printf("%-10s | %-18s | %-18s%n", "n", "mergeSort", "hybridMergeSort");
    System.out.println("----------------------------------------------------");

    for (int n : sizes) {
      int[] base = randomArray(n, rnd);
      int repeats = (n <= 10_000) ? 100 : 30;

      long mergeTotal = 0;
      long hybridTotal = 0;

      for (int r = 0; r < repeats; r++) {
        int[] copy1 = Arrays.copyOf(base, n);
        long t1 = System.nanoTime();
        task_21_10_26.mergeSort(copy1);
        mergeTotal += System.nanoTime() - t1;

        int[] copy2 = Arrays.copyOf(base, n);
        long t2 = System.nanoTime();
        hybridMergeSort(copy2);
        hybridTotal += System.nanoTime() - t2;
      }

      System.out.printf("%-10d | %-18.4f | %-18.4f%n",
          n,
          (mergeTotal / 1_000_000.0) / repeats,
          (hybridTotal / 1_000_000.0) / repeats);
    }
  }

  public static void main(String[] args) {
    TestRunner runner = new TestRunner("Задание 9: Quicksort, Quickselect, Hybrid MergeSort");

    runner.check("quicksort [5, 2, 9, 1, 5, 6]",
        () -> {
          int[] a = {5, 2, 9, 1, 5, 6};
          quicksort(a);
          return Arrays.toString(a);
        },
        "[1, 2, 5, 5, 6, 9]");

    runner.check("quickselect (3-я статистика в [7, 10, 4, 3, 20, 15])",
        () -> {
          int[] a = {7, 10, 4, 3, 20, 15};
          return quickselect(a, 3);
        },
        7);

    runner.check("quickselect (медиана для n=5 в [9, 1, 8, 2, 5])",
        () -> {
          int[] a = {9, 1, 8, 2, 5};
          return quickselect(a, a.length / 2);
        },
        2);

    runner.check("hybridMergeSort (массив длины 50 > порога 32)",
        () -> {
          int[] a = new Random(1).ints(50, -100, 100).toArray();
          int[] expected = Arrays.copyOf(a, a.length);
          Arrays.sort(expected);
          hybridMergeSort(a);
          return Arrays.equals(a, expected);
        },
        true);

    runner.summary();

    runBenchmarks();
  }
}
