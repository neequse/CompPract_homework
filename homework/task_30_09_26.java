// https://github.com/dmvdavydov/CompPract_1bach/issues/6

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;
import java.lang.reflect.Array;
import java.lang.Math;

public class task_30_09_26 {
	public static void main(String[] args) {
		Scanner console = new Scanner(System.in);

		int[] A = randomArray(10000, -1024, 1025);
		printlnArray(A);

		System.out.println("Максимум. моя функция: " + maxArray(A)
						   + ", встроенная функция: " + Arrays.stream(A).max().getAsInt());
		System.out.println("Минимум. моя функция: " + minArray(A)
						   + ", встроенная функция: " + Arrays.stream(A).min().getAsInt());
		System.out.println("сумма всех элементов массива: " + sumArray(A));
		System.out.println("среднее арифметическое элементов массива: " + arithmeticMean(A));
		System.out.println("количество элементов больше среднего арифметического: " + countAboveMean(A));

		System.out.print("введите значение для поиска в массиве: ");
		int t = console.nextInt();
		System.out.println("индекс этого значения в массиве: " + findInArray(A, t));

		// закон больших чисел
		System.out.println("будем проверять векторы всё больших размеров");
		int[] sizes = {20, 3_000, 500_000, 10_000_000};

		for (int k = 0; k < sizes.length; k++) {
			int len = sizes[k];
			System.out.println("проверим n=" + len + ".");
			float[] arr = randomArray(len, 0f, 1f);
			double avg = arithmeticMean(arr);
			System.out.println("среднее арифметическое: " + avg);
			System.out.println("разница с 0.5: " + Math.abs(0.5 - avg) + "\n");
		}

		// сумма цифр дробных порядков
		System.out.println("Сумма цифр после десятичного разделителя.");
		double[] nums = {3.9E7, 3.9E-9, 3.1415926, 27.1828};
		for (double num : nums) System.out.println("для числа: " + num + '\t' + "равна: " + sumFractionDigits(num));

		// myRound
		System.out.println("");
		double[] testNums = {3.14159, 2.5, -2.5, 2.4, -2.4, 0.125, 1234.5678};
		int[] powers = {0, 1, 2, 3, -1, -2};
		for (double num : testNums) {
			for (int p : powers) {
				System.out.printf("myRound(%.4f, %d) = %.6f%n", num, p, myRound(num, p));
			}
			System.out.println();
		}
	}


	public static void printlnArray(Object arr) {
		int len = Array.getLength(arr);
		System.out.print('[');
		for (int i = 0; i < len; i++) {
			if (i > 0) System.out.print(", ");
			System.out.print(Array.get(arr, i));
		}
		System.out.println(']');
	}


	private static final Random RANDOM = new Random();
	public static int[] randomArray(int len, int origin, int bound) {
		int[] arr = new int[len];
		for (int i = 0; i < len; i++) arr[i] = RANDOM.nextInt(origin, bound);
		return arr;
	}
	public static float[] randomArray(int len, float origin, float bound) {
		float[] arr = new float[len];
		for (int i = 0; i < len; i++) arr[i] = RANDOM.nextFloat(origin, bound);
		return arr;
	}
	public static double[] randomArray(int len, double origin, double bound) {
		double[] arr = new double[len];
		for (int i = 0; i < len; i++) arr[i] = RANDOM.nextDouble(origin, bound);
		return arr;
	}


	public static int maxArray(int[] arr) {
		int max = arr[0];
		for (int i = 1; i < arr.length; i++) if (arr[i] > max) max = arr[i];
		return max;
	}
	public static float maxArray(float[] arr) {
		float max = arr[0];
		for (int i = 1; i < arr.length; i++) if (arr[i] > max) max = arr[i];
		return max;
	}
	public static double maxArray(double[] arr) {
		double max = arr[0];
		for (int i = 1; i < arr.length; i++) if (arr[i] > max) max = arr[i];
		return max;
	}


	public static int minArray(int[] arr) {
		int min = arr[0];
		for (int i = 1; i < arr.length; i++) if (arr[i] < min) min = arr[i];
		return min;
	}
	public static float minArray(float[] arr) {
		float min = arr[0];
		for (int i = 1; i < arr.length; i++) if (arr[i] < min) min = arr[i];
		return min;
	}
	public static double minArray(double[] arr) {
		double min = arr[0];
		for (int i = 1; i < arr.length; i++) if (arr[i] < min) min = arr[i];
		return min;
	}


	public static int findInArray(int[] arr, int target) {
		for (int i = 0; i < arr.length; i++) if (arr[i] == target) return i;
		return -1;
	}
	public static int findInArray(float[] arr, float target) {
		for (int i = 0; i < arr.length; i++) if (arr[i] == target) return i;
		return -1;
	}
	public static int findInArray(double[] arr, double target) {
		for (int i = 0; i < arr.length; i++) if (arr[i] == target) return i;
		return -1;
	}


	public static int sumArray(int[] arr) {
		int r = 0;
		for (int v : arr) r += v;
		return r;
	}
	public static double sumArray(float[] arr) {
		double r = 0;
		for (float v : arr) r += v;
		return r;
	}
	public static double sumArray(double[] arr) {
		double r = 0;
		for (double v : arr) r += v;
		return r;
	}


	public static double arithmeticMean(int[] arr) {
		return (double) sumArray(arr) / arr.length;
	}
	public static double arithmeticMean(float[] arr) {
		return sumArray(arr) / arr.length;
	}
	public static double arithmeticMean(double[] arr) {
		return sumArray(arr) / arr.length;
	}


	public static int countAboveMean(int[] arr) {
		double mean = arithmeticMean(arr);
		int counter = 0;
		for (int v : arr) if (v > mean) counter++;
		return counter;
	}
	public static int countAboveMean(float[] arr) {
		double mean = arithmeticMean(arr);
		int counter = 0;
		for (float v : arr) if (v > mean) counter++;
		return counter;
	}
	public static int countAboveMean(double[] arr) {
		double mean = arithmeticMean(arr);
		int counter = 0;
		for (double v : arr) if (v > mean) counter++;
		return counter;
	}


	public static double myRound(double number, int power) {
		double exp = Math.pow(10, power);
		double real = number * exp;
		double round = (real >= 0) ? Math.floor(real + 0.5) : Math.ceil(real - 0.5);
		return round / exp;
	}


	public static int sumFractionDigits(double num) {
		String s = Double.toString(Math.abs(num));
		int ePos = s.indexOf('E');
		String mantissa = (ePos == -1) ? s : s.substring(0, ePos);
		int exp = (ePos == -1) ? 0 : Integer.parseInt(s.substring(ePos + 1));

		String digits = "";
		for (int i = 0; i < mantissa.length(); i++) {
			char c = mantissa.charAt(i);
			if (c == '.') exp += digits.length();
			else digits += c;
		}

		int sum = 0;
		for (int i = Math.max(exp, 0); i < digits.length(); i++) sum += digits.charAt(i) - '0';
		return sum;
	}
}