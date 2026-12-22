package recursion;

public class NumbersPrint {
	public static void printNumber(int n) {

        if (n > 5) { 
            return;
        }

        System.out.println(n); //1 2 3

        printNumber(n + 1); //4
    }

    public static void main(String[] args) {

        printNumber(1);
    }
}
