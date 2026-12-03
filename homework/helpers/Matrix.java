package homework.helpers;

import java.util.Random;

public class Matrix {
  private int rows;
  private int cols;
  private int[][] data;

  public Matrix(int rows, int cols) {
    if (rows <= 0 || cols <= 0)
      throw new IllegalArgumentException("rows and cols must be positive: " + rows + "×" + cols);
    this.rows = rows;
    this.cols = cols;
    this.data = new int[rows][cols];
  }

  public Matrix(int[][] data) {
    if (data == null || data.length == 0)
      throw new IllegalArgumentException("matrix data must not be empty");
    if (data[0].length == 0)
      throw new IllegalArgumentException("matrix must have at least one column");
    this.rows = data.length;
    this.cols = data[0].length;
    this.data = new int[rows][cols];
    for (int i = 0; i < rows; i++) {
      if (data[i] == null)
        throw new IllegalArgumentException("row " + i + " is null");
      if (data[i].length != cols)
        throw new IllegalArgumentException(
            "ragged array: row " + i + " has length " + data[i].length + ", expected " + cols);
      System.arraycopy(data[i], 0, this.data[i], 0, cols);
    }
  }

  public Matrix(Matrix other) {
    this.rows = other.rows;
    this.cols = other.cols;
    this.data = new int[rows][cols];
    for (int i = 0; i < rows; i++)
      System.arraycopy(other.data[i], 0, this.data[i], 0, cols);
  }

  public Matrix copy() {
    return new Matrix(this);
  }

  public int getElem(int row, int col) {
    if (row < 0 || row >= this.rows)
      throw new IndexOutOfBoundsException("row: " + row);
    if (col < 0 || col >= this.cols)
      throw new IndexOutOfBoundsException("col: " + col);
    return this.data[row][col];
  }

  public int getRows() {
    return rows;
  }

  public int getCols() {
    return cols;
  }

  public Matrix getRow(int row) {
    if (row < 0 || row >= this.rows)
      throw new IndexOutOfBoundsException("row: " + row);
    Matrix result = new Matrix(1, this.cols);
    for (int j = 0; j < this.cols; j++) {
      result.data[0][j] = this.data[row][j];
    }
    return result;
  }

  public Matrix getColumn(int col) {
    if (col < 0 || col >= this.cols)
      throw new IndexOutOfBoundsException("col: " + col);
    Matrix result = new Matrix(this.rows, 1);
    for (int i = 0; i < this.rows; i++) {
      result.data[i][0] = this.data[i][col];
    }
    return result;
  }

  public Matrix addColumn(int index, Matrix column) throws IncompatibleMatrixException {
    if (index < 0 || index > this.cols)
      throw new IndexOutOfBoundsException("index: " + index);
    if (column.rows != this.rows) {
      throw new IncompatibleMatrixException("cant merge incompatible matrices. incompatible rows: "
          + this.rows + " and " + column.rows);
    }
    if (column.cols != 1) {
      throw new IncompatibleMatrixException(
          "column matrix must have exactly 1 column, but has: " + column.cols);
    }

    int[][] newData = new int[this.rows][this.cols + 1];
    for (int i = 0; i < this.rows; i++) {
      for (int j = 0; j < newData[i].length; j++) {
        if (j < index)
          newData[i][j] = this.data[i][j];
        else if (j == index)
          newData[i][j] = column.data[i][0];
        else
          newData[i][j] = this.data[i][j - 1];
      }
    }
    this.data = newData;
    this.cols++;
    return this;
  }

  public Matrix addRow(int index, Matrix row) throws IncompatibleMatrixException {
    if (index < 0 || index > this.rows)
      throw new IndexOutOfBoundsException("index: " + index);
    if (row.cols != this.cols) {
      throw new IncompatibleMatrixException(
          "cant merge incompatible matrices. incompatible columns: " + this.cols + " and "
              + row.cols);
    }
    if (row.rows != 1) {
      throw new IncompatibleMatrixException(
          "row matrix must have exactly 1 row, but has: " + row.rows);
    }

    int[][] newData = new int[this.rows + 1][this.cols];
    for (int i = 0; i < newData.length; i++) {
      for (int j = 0; j < newData[0].length; j++) {
        if (i < index) {
          newData[i][j] = this.data[i][j];
        } else if (i == index) {
          newData[i][j] = row.data[0][j];
        } else {
          newData[i][j] = this.data[i - 1][j];
        }
      }
    }
    this.data = newData;
    this.rows++;
    return this;
  }

  public static Matrix transposed(Matrix mx) {
    Matrix T = new Matrix(mx.cols, mx.rows);
    for (int i = 0; i < mx.rows; i++)
      for (int j = 0; j < mx.cols; j++)
        T.data[j][i] = mx.data[i][j];
    return T;
  }

  public Matrix transpose() {
    Matrix temp = transposed(this);
    this.rows = temp.rows;
    this.cols = temp.cols;
    this.data = temp.data;

    return this;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    for (int i = 0; i < rows; i++) {
      sb.append("[");
      for (int j = 0; j < cols; j++) {
        sb.append(data[i][j]);
        if (j < cols - 1)
          sb.append(", ");
      }
      sb.append("]");
      if (i < rows - 1)
        sb.append("\n");
    }
    return sb.toString();
  }

  public void println() {
    int[] maxWidth = new int[this.cols];
    for (int row = 0; row < this.rows; row++) {
      for (int col = 0; col < this.cols; col++) {
        int len = String.valueOf(this.data[row][col]).length();
        if (len > maxWidth[col]) {
          maxWidth[col] = len;
        }
      }
    }
    for (int row = 0; row < this.rows; row++) {
      System.out.print("[");
      for (int col = 0; col < this.cols; col++) {
        String element = String.valueOf(this.data[row][col]);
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
      System.out.println("]");
    }
  }

  @Override
  public boolean equals(Object o) {
    if (this == o)
      return true;
    if (!(o instanceof Matrix))
      return false;
    Matrix m = (Matrix) o;
    if (rows != m.rows || cols != m.cols)
      return false;
    for (int i = 0; i < rows; i++)
      for (int j = 0; j < cols; j++)
        if (data[i][j] != m.data[i][j])
          return false;
    return true;
  }

  // Arithmetic
  public static Matrix identity(int n) {
    Matrix mx = new Matrix(n, n);
    for (int i = 0; i < n; i++)
      mx.data[i][i] = 1;
    return mx;
  }

  public static Matrix sum(Matrix mx1, Matrix mx2) throws IncompatibleMatrixException {
    if (mx1.rows != mx2.rows || mx1.cols != mx2.cols)
      throw new IncompatibleMatrixException("cannot add matrices of sizes: " + mx1.rows + "×"
          + mx1.cols + " and " + mx2.rows + "×" + mx2.cols);
    Matrix temp = new Matrix(mx1.rows, mx1.cols);
    for (int i = 0; i < temp.rows; i++)
      for (int j = 0; j < temp.cols; j++)
        temp.data[i][j] = mx1.data[i][j] + mx2.data[i][j];
    return temp;
  }

  public static Matrix difference(Matrix mx1, Matrix mx2) throws IncompatibleMatrixException {
    return sum(mx1, scale(mx2, -1));
  }

  public static Matrix scale(Matrix mx, int multiplier) {
    Matrix temp = new Matrix(mx.rows, mx.cols);
    for (int i = 0; i < temp.rows; i++)
      for (int j = 0; j < temp.cols; j++)
        temp.data[i][j] = multiplier * mx.data[i][j];
    return temp;
  }

  public static Matrix product(Matrix mx1, Matrix mx2) throws IncompatibleMatrixException {
    if (mx1.cols != mx2.rows)
      throw new IncompatibleMatrixException("cannot multiply matrices of sizes: " + mx1.rows + "×"
          + mx1.cols + " and " + mx2.rows + "×" + mx2.cols);
    int rows = mx1.rows;
    int inner = mx1.cols;
    int columns = mx2.cols;
    Matrix temp = new Matrix(rows, columns);

    for (int i = 0; i < rows; i++) {
      for (int k = 0; k < inner; k++) {
        int mx1_ik = mx1.data[i][k];
        for (int j = 0; j < columns; j++) {
          temp.data[i][j] += mx1_ik * mx2.data[k][j];
        }
      }
    }
    return temp;
  }

  public Matrix add(Matrix mx) throws IncompatibleMatrixException {
    Matrix temp = sum(this, mx);
    this.data = temp.data;
    return this;
  }

  public Matrix subtract(Matrix mx) throws IncompatibleMatrixException {
    this.data = difference(this, mx).data;
    return this;
  }

  public Matrix multiply(int multiplier) {
    Matrix temp = scale(this, multiplier);
    this.data = temp.data;
    return this;
  }

  public Matrix multiply(Matrix mx) throws IncompatibleMatrixException {
    Matrix temp = product(this, mx);
    this.rows = temp.rows;
    this.cols = temp.cols;
    this.data = temp.data;
    return this;
  }

  private static final Random RANDOM = new Random();
  public static final int RANDOM_INT_BOUND = 64;

  public static Matrix random(int rows, int cols) {
    Matrix mx = new Matrix(rows, cols);
    for (int i = 0; i < rows; i++)
      for (int j = 0; j < cols; j++)
        mx.data[i][j] = RANDOM.nextInt(RANDOM_INT_BOUND);
    return mx;
  }

  public static class IncompatibleMatrixException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    private static final String DEFAULT = "incompatible matrices";

    public IncompatibleMatrixException(String message) {
      super(message);
    }

    public IncompatibleMatrixException() {
      super(DEFAULT);
    }
  }
}
