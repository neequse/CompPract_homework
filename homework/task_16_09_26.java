// https://github.com/dmvdavydov/CompPract_1bach/issues/4
public class task_16_09_26 {
	public static void main(String[] args) {
		System.out.println("Перевёрнутое число: "+reverse(13450));
		// System.out.println("Перевёрнутое число: "+(int)reverse(13450));
		bounds(12d, 14d, 14d, 15d);
		numGenerator(17);
	}
	
	
	public static String reverse(int n) {
	    // не сказано что число не имеет нулей, поэтому я написал вот это чудище
	    // сменил сигнатуру функции и использовал рекурсию - это вроде не запрещено
	    if (n==0) return "0";
	    int digit=n%10;
	    if (digit==0) return ("0"+reverse(n/10));
	    else { // REMARK: забыли закрыть блок else {...}, а в остальном всё хорошо
	        long rev=0;
			// лонг потому что не все перевёртыши поместятся в инт
	        while (n>0) {
	            rev=rev*10+n%10;
	            n/=10;
	        }
	    return ""+rev;
		// если хвостовые нули не нужны, то достаточно явно перевести в целочисленный тип данных как на 5-ой строке
	}
	
	
	public static void bounds(double A, double B, double C, double D) {
	    if (A>B || C>D) System.out.println("Это не отрезки вообще-то");
	    else {
	        double E=Math.max(A, C);
	        double F=Math.min(B, D);
	        if (E>F) System.out.println("∅");
	        else if (E==F) // эпсилона не надо
	            System.out.println("Пересечение равно точке: {"+E+"}");
	            else System.out.println("Пересечение равно отрезку: ["+E+"; "+F+"]");
	    }
	}
	
	public static void numGenerator(int n) {
	    if (0<n && n<28) {
	        int counter=0;
	        for (int x=1; x<10; x++) {
	            for (int y=0; y<10; y++) {
	                for (int z=0; z<10; z++) {
	                    if (x+y+z==n) counter++;
	                }
	            }
	        }
	        System.out.println("Количество трёхзначных чисел с суммой цифр "+n+" равно: "+counter);
	        
	    }
	    
	    else System.out.println("Нету таких чисел");
	    
	}
	
}
