package homework.helpers;

public class Calculator {
  public static int add(int a, int b) {
    checkOverValueAdd(a, b);
    return a + b;
  }

  public static int subtract(int a, int b) throws OverValueException {
    if (b == Integer.MIN_VALUE && a >= 0) {
        throw new OverValueException("Ошибка переполнения типа int при вычитании целых чисел");
    } else if (b == Integer.MIN_VALUE) return (b - a) * (-1);
    return add(a, -b);
  }

  public static int divide(int a, int b) {
    checkOverValueDivide(a, b);
    return a / b;
  }

  public static int multiply(int a, int b) {
    checkOverValueMultiply(a, b);
    return a * b;
  }

  static void checkOverValueAdd(int a, int b) throws OverValueException {
    if ((b > 0 && a > Integer.MAX_VALUE - b) || (b < 0 && a < Integer.MIN_VALUE - b))
      throw new OverValueException("Ошибка переполнения типа int при суммировании целых чисел");
  }

  static void checkOverValueMultiply(int a, int b) throws OverValueException {
    int c = a * b;
    boolean mismatch = (a != 0) && (c / a != b);
    boolean overflow = (a == -1 && b == Integer.MIN_VALUE);
    if (mismatch || overflow)
      throw new OverValueException("Ошибка переполнения типа int при умножении целых чисел");
  }

  static void checkOverValueDivide(int a, int b) throws OverValueException {
    if (b == 0)
      throw new ArithmeticException("на 0 нельзя делить");
    if (a == Integer.MIN_VALUE && b == -1)
      throw new OverValueException("Ошибка переполнения типа int при делении целых чисел");
  }

  public static class OverValueException extends RuntimeException {
    public OverValueException(String message) {
      super(message);
    }
  }
}