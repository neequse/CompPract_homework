// https://github.com/dmvdavydov/CompPract_1bach/issues/11

package homework;

import homework.helpers.Matrix;
import homework.helpers.Calculator;
import homework.helpers.TestRunner;

public class task_25_11_26 {
  public static void main(String[] args) {
    MatrixTest();
    CalculatorTest();
  }
  
  public static void MatrixTest() {
    Matrix a2x3 = new Matrix(new int[][] { { 1, 2, 3 }, { 4, 5, 6 } });
    Matrix b3x2 = new Matrix(new int[][] { { 7, 8 }, { 9, 10 }, { 11, 12 } });
    Matrix expected2x2 = new Matrix(new int[][] { { 58, 64 }, { 139, 154 } });
    Matrix expected3x4 = new Matrix(new int[][] { { 1, 2, 3, 10 }, { 4, 5, 6, 11 }, { 7, 8, 9, 12 } });
    Matrix row = new Matrix(new int[][] { { 7, 8, 9 } });
    Matrix column = new Matrix(new int[][] { { 10 }, { 11 }, { 12 } });
    Matrix expectedSum = new Matrix(new int[][] { { 1 + 7, 2 + 9, 3 + 11 }, { 4 + 8, 5 + 10, 6 + 12 } });

    TestRunner t = new TestRunner("Тесты матриц");
    
    t.check("статическое произведение 2×3 и 3×2", () -> Matrix.product(a2x3, b3x2), expected2x2);
    t.checkThrows("статическое произведение 2×3 и 2×3", () -> Matrix.product(a2x3, a2x3), Matrix.IncompatibleMatrixException.class);
    t.check("мутирующее произведение 2×3 и 3×2", () -> a2x3.copy().multiply(b3x2), expected2x2);
    t.checkThrows("мутирующее произведение 3×2 и 3×2", () -> b3x2.copy().multiply(b3x2), Matrix.IncompatibleMatrixException.class);
    t.check("добавление строк и столбцов", () -> a2x3.copy().addRow(2, row).addColumn(3, column), expected3x4);
    t.check("мутирующее сложение с транспонированной матрицей", () -> a2x3.copy().add(Matrix.transposed(b3x2)), expectedSum);
    t.check("мутирующее вычитание с инвариантом", () -> a2x3.copy().add(Matrix.transposed(b3x2)).subtract(Matrix.transposed(b3x2)), a2x3);
    t.check("статическая разность", () -> Matrix.difference(a2x3, a2x3), new Matrix(2, 3));
    
    t.summary();
  }
  
  public static void CalculatorTest() {
    int MAX = Integer.MAX_VALUE;
    int MIN = Integer.MIN_VALUE;
    
    TestRunner t = new TestRunner("Калькулятор");
    
    // сложение 
    t.check("сложить 2+3", () -> Calculator.add(2, 3), 5);
    t.checkThrows("сложить MAX+1", () -> Calculator.add(MAX, 1), Calculator.OverValueException.class);
    t.checkThrows("сложить MIN+(-1)", () -> Calculator.add(MIN, -1), Calculator.OverValueException.class);

    // вычитание
    t.check("вычесть 5-3", () -> Calculator.subtract(5, 3), 2);
    t.checkThrows("вычесть 0-MIN", () -> Calculator.subtract(0, MIN), Calculator.OverValueException.class);
    t.checkThrows("вычесть MIN-1", () -> Calculator.subtract(MIN, 1), Calculator.OverValueException.class);

    // умножение
    t.check("умножить 6*7", () -> Calculator.multiply(6, 7), 42);
    t.checkThrows("умножить -1*MIN", () -> Calculator.multiply(-1, MIN), Calculator.OverValueException.class);
    t.checkThrows("умножить MIN*-1", () -> Calculator.multiply(MIN, -1), Calculator.OverValueException.class);
    t.checkThrows("умножить MAX*2", () -> Calculator.multiply(MAX, 2), Calculator.OverValueException.class);

    // деление
    t.check("поделить 10/2", () -> Calculator.divide(10, 2), 5);
    t.checkThrows("поделить 1/0", () -> Calculator.divide(1, 0), ArithmeticException.class);
    t.checkThrows("поделить MIN/-1", () -> Calculator.divide(MIN, -1), Calculator.OverValueException.class);
    
    t.summary();
  }
}
