// https://github.com/dmvdavydov/CompPract_1bach/issues/10

import homework.helpers.matrixHelper;
import java.util.Arrays;
import java.util.function.Supplier;

public class task_11_11_26 {
  public static void main(String[] args) {
    matrices();
    System.out.println();
    comparison(100, 20);
    // извините, чем сложнее задание чем интереснее его делать
    // я обязательно сделаю задания 8 и 9 обещаю
    // ... когда-нибудь 
  }

  public static void matrices() {
    // матрицы заполняются числами от 0 до bound = 64
    int size = 4; // размер квадратных матрицы
    int[][] A = matrixHelper.randomMatrix(size, size);
    int[][] B = matrixHelper.randomMatrix(size, size);

    System.out.println("=== Исходные матрицы ===");
    System.out.println("Матрица A:");
    matrixHelper.printlnMatrix(A);
    System.out.println("Матрица B:");
    matrixHelper.printlnMatrix(B);
    System.out.println();

    // сложение
    int[][] C = matrixHelper.addMX(A, B);
    System.out.println("=== Сложение A + B ===");
    matrixHelper.printlnMatrix(C);
    System.out.println();

    // вычитание
    int[][] D = matrixHelper.subtractMX(A, B);
    System.out.println("=== Вычитание A - B ===");
    matrixHelper.printlnMatrix(D);
    System.out.println();

    // перемножение матриц
    int[][] E = matrixHelper.productMX_MX(A, B);
    System.out.println("=== Перемножение A * B ===");
    matrixHelper.printlnMatrix(E);
    System.out.println();

    // умножение матрицы на число
    int[][] F = matrixHelper.productNum_MX(A, 3);
    System.out.println("=== Умножение A на число 3 ===");
    matrixHelper.printlnMatrix(F);
    System.out.println();

    // сумма элементов
    int sumA = matrixHelper.sum(A);
    int sumB = matrixHelper.sum(B);
    int sumC = matrixHelper.sum(C);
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
    matrixHelper.printlnMatrix(X);
    System.out.println("Y:");
    matrixHelper.printlnMatrix(Y);
    System.out.println("X + Y:");
    matrixHelper.printlnMatrix(matrixHelper.addMX(X, Y));
    System.out.println("X - Y:");
    matrixHelper.printlnMatrix(matrixHelper.subtractMX(X, Y));
    System.out.println("X * Y:");
    matrixHelper.printlnMatrix(matrixHelper.productMX_MX(X, Y));
    System.out.println("sum(X) = " + matrixHelper.sum(X) + ", sum(Y) = " + matrixHelper.sum(Y));
  }

  public static void comparison(int sizeMX, int sizeSample) {
    System.out.println("Сравнение произведения матриц с разными внешними циклами");
    System.out.println("Матрицы размера " + sizeMX + "×" + sizeMX + ", считаются по " + sizeSample
        + " раз каждая.");
    int[][] A = matrixHelper.randomMatrix(sizeMX, sizeMX);
    int[][] B = matrixHelper.randomMatrix(sizeMX, sizeMX);
    long[] rowMajor = bench(sizeSample, () -> matrixHelper.comparison_RowMajor(A, B));
    long[] colMajor = bench(sizeSample, () -> matrixHelper.comparison_ColumnMajor(A, B));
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
    // прогрев +10 итераций и перезапись послених в первые
    for (int i = 0; i < sampleSize + 10; i++) {
      long start = System.nanoTime();
      function.get();
      res[i % sampleSize] = System.nanoTime() - start;
    }
    return res;
  }
}