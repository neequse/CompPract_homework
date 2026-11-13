// https://github.com/dmvdavydov/CompPract_1bach/issues/10

import homework.helpers.MatrixHelper;
import java.util.Arrays;
import java.util.function.Supplier;

public class task_11_11_26 {
  public static void main(String[] args) {
    matrices();
    System.out.println();
    for (int size : new int[] { 20, 50, 100, 200, 300, 500, 1000 }) {
      comparison(size, 10);
      System.out.println();
    }
    // извините, чем сложнее задание чем интереснее его делать
    // я обязательно сделаю задания 8 и 9 обещаю
    // ... когда-нибудь
  }

  public static void matrices() {
    // матрицы заполняются числами от 0 до bound = 64
    int size = 4; // размер квадратных матрицы
    int[][] A = MatrixHelper.randomMatrix(size, size);
    int[][] B = MatrixHelper.randomMatrix(size, size);

    System.out.println("=== Исходные матрицы ===");
    System.out.println("Матрица A:");
    MatrixHelper.printlnMatrix(A);
    System.out.println("Матрица B:");
    MatrixHelper.printlnMatrix(B);
    System.out.println();

    // сложение
    int[][] C = MatrixHelper.addMX(A, B);
    System.out.println("=== Сложение A + B ===");
    MatrixHelper.printlnMatrix(C);
    System.out.println();

    // вычитание
    int[][] D = MatrixHelper.subtractMX(A, B);
    System.out.println("=== Вычитание A - B ===");
    MatrixHelper.printlnMatrix(D);
    System.out.println();

    // перемножение матриц
    int[][] E = MatrixHelper.productMX_MX(A, B);
    System.out.println("=== Перемножение A * B ===");
    MatrixHelper.printlnMatrix(E);
    System.out.println();

    // умножение матрицы на число
    int[][] F = MatrixHelper.productNum_MX(3, A);
    System.out.println("=== Умножение A на число 3 ===");
    MatrixHelper.printlnMatrix(F);
    System.out.println();

    // сумма элементов
    int sumA = MatrixHelper.sum(A);
    int sumB = MatrixHelper.sum(B);
    int sumC = MatrixHelper.sum(C);
    System.out.println("=== Сумма элементов ===");
    System.out.println("Сумма элементов A = " + sumA);
    System.out.println("Сумма элементов B = " + sumB);
    System.out.println("Сумма элементов (A + B) = " + sumC);
    System.out.println("Проверка: sum(A) + sum(B) = " + (sumA + sumB));
    System.out.println();

    // проверка арифметики на числах
    System.out.println("=== Проверка на простом примере ===");
    int[][] X = { { 1, 2 }, { 3, 4 } };
    int[][] Y = { { 5, 6 }, { 7, 8 } };
    System.out.println("X:");
    MatrixHelper.printlnMatrix(X);
    System.out.println("Y:");
    MatrixHelper.printlnMatrix(Y);
    System.out.println("X + Y:");
    MatrixHelper.printlnMatrix(MatrixHelper.addMX(X, Y));
    System.out.println("X - Y:");
    MatrixHelper.printlnMatrix(MatrixHelper.subtractMX(X, Y));
    System.out.println("X * Y:");
    MatrixHelper.printlnMatrix(MatrixHelper.productMX_MX(X, Y));
    System.out.println("sum(X) = " + MatrixHelper.sum(X) + ", sum(Y) = " + MatrixHelper.sum(Y));
  }

  public static void comparison(int sizeMX, int sizeSample) {
    System.out.println("Сравнение произведения матриц с разными внешними циклами");
    System.out.println("Матрицы размера " + sizeMX + "×" + sizeMX + ", считаются по " + sizeSample
        + " раз каждая.");
    int[][] A = MatrixHelper.randomMatrix(sizeMX, sizeMX);
    int[][] B = MatrixHelper.randomMatrix(sizeMX, sizeMX);
    long[] rowMajor = bench(sizeSample, () -> MatrixHelper.comparison_RowMajor(A, B));
    long[] colMajor = bench(sizeSample, () -> MatrixHelper.comparison_ColumnMajor(A, B));
    double time1 = Arrays.stream(rowMajor).average().orElse(0) / 1_000_000;
    double time2 = Arrays.stream(colMajor).average().orElse(0) / 1_000_000;
    double diff = Math.abs(time1 - time2) / Math.min(time1, time2) * 100;
    String faster = time2 < time1 ? "colMajor" : "rowMajor";

    System.out.println("Результаты замеров:");
    System.out.println("rowMajor avg = " + time1 + " мс");
    System.out.println("colMajor avg = " + time2 + " мс");
    System.out.printf("%s быстрее на %.1f%%%n", faster, diff);
  }

  public static long[] bench(int sampleSize, Supplier<?> function) {
    long[] res = new long[sampleSize];
    // прогрев +10 итераций и перезапись последних в первые
    for (int i = 0; i < sampleSize + 10; i++) {
      long start = System.nanoTime();
      function.get();
      res[i % sampleSize] = System.nanoTime() - start;
    }
    return res;
  }
}
