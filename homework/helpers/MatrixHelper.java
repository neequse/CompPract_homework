package homework.helpers;

import java.util.Random;

public class MatrixHelper {
  static int bound = 64;

  // сумма
  public static int sum(int[] array) {
    int total = 0;
    for (int i = 0; i < array.length; i++)
      total += array[i];
    return total;
  }

  public static int sum(int[][] matrix) {
    int total = 0;
    for (int row = 0; row < matrix.length; row++)
      total += sum(matrix[row]);
    return total;
  }

  // вывод с выравниванием
  public static void printArray(int[] arr) {
    System.out.print("[");
    for (int i = 0; i < arr.length; i++) {
      if (i == 0)
        System.out.print(arr[i]);
      else
        System.out.print(", \t" + arr[i]);
    }
    System.out.print("]");
  }

  public static void printMatrix(int[][] mx) {
    int columns = mx[0].length;
    int[] maxWidth = new int[columns];
    for (int row = 0; row < mx.length; row++) {
      for (int col = 0; col < columns; col++) {
        int len = String.valueOf(mx[row][col]).length();
        if (len > maxWidth[col]) {
          maxWidth[col] = len;
        }
      }
    }
    for (int row = 0; row < mx.length; row++) {
      System.out.print("[");
      for (int col = 0; col < columns; col++) {
        String element = String.valueOf(mx[row][col]);
        int padding = maxWidth[col] - element.length();

        if (col == 0) {
          for (int p = 0; p < padding; p++)
            System.out.print(" ");
          System.out.print(element);
        } else {
          System.out.print(", \t");
          for (int p = 0; p < padding; p++)
            System.out.print(" ");
          System.out.print(element);
        }
      }
      if (row == mx.length - 1)
        System.out.print("]");
      else
        System.out.println("]");
    }
  }

  public static void printlnArray(int[] mx) {
    printArray(mx);
    System.out.println();
  }

  public static void printlnMatrix(int[][] mx) {
    printMatrix(mx);
    System.out.println();
  }

  // генерация
  private static Random RANDOM = new Random();

  public static int[] randomArray(int len) {
    int[] array = new int[len];
    for (int i = 0; i < len; i++)
      array[i] = RANDOM.nextInt(bound);
    return array;
  }

  public static int[][] randomMatrix(int rows, int columns) {
    int[][] matrix = new int[rows][columns];
    for (int i = 0; i < rows; i++) {
      for (int j = 0; j < columns; j++) {
        matrix[i][j] = RANDOM.nextInt(bound);
      }
    }
    return matrix;
  }

  // арифметика
  public static int[][] addMX(int[][] mx1, int[][] mx2) {
    int rows = mx1.length;
    int columns = mx1[0].length;
    int[][] matrix = new int[rows][columns];
    for (int i = 0; i < rows; i++) {
      for (int j = 0; j < columns; j++)
        matrix[i][j] = mx1[i][j] + mx2[i][j];
    }
    return matrix;
  }

  public static int[][] productNum_MX(int multiplier, int[][] mx) {
    int rows = mx.length;
    int columns = mx[0].length;
    int[][] matrix = new int[rows][columns];
    for (int i = 0; i < rows; i++) {
      for (int j = 0; j < columns; j++) {
        matrix[i][j] = multiplier * mx[i][j];
      }
    }
    return matrix;
  }

  public static int[][] subtractMX(int[][] mx1, int[][] mx2) {
    return addMX(mx1, productNum_MX(-1, mx2));
  }

  public static int[][] productMX_MX(int[][] mx1, int[][] mx2) {
    int rows = mx1.length;
    int inner = mx1[0].length;
    int columns = mx2[0].length;
    int[][] matrix = new int[rows][columns];

    for (int i = 0; i < rows; i++) {
      for (int k = 0; k < inner; k++) {
        int mx1_ik = mx1[i][k];
        for (int j = 0; j < columns; j++) {
          matrix[i][j] += mx1_ik * mx2[k][j];
        }
      }
    }
    return matrix;
  }

  // для сравнения

  public static int[][] comparison_RowMajor(int[][] mx1, int[][] mx2) {
    return productMX_MX(mx1, mx2);
  }

  public static int[][] comparison_ColumnMajor(int[][] mx1, int[][] mx2) {
    int rows = mx1.length;
    int inner = mx1[0].length;
    int columns = mx2[0].length;
    int[][] matrix = new int[rows][columns];
    for (int j = 0; j < columns; j++)
      for (int k = 0; k < inner; k++) {
        int mx2_kj = mx2[k][j];
        for (int i = 0; i < rows; i++)
          matrix[i][j] += mx1[i][k] * mx2_kj;
      }
    return matrix;
  }
}