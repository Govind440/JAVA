class TailRecursion {

    static void printNumbers(int n) {
        if (n == 0)
            return;

        System.out.println(n);
        printNumbers(n - 1); // last statement → tail recursion
    }

    public static void main(String args[]) {
        printNumbers(5);
    }
}