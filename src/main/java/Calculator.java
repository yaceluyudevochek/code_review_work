public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int dif(int a, int b) {
        return a - b;
    }

    public int div(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Деление на ноль");
        }
        return a / b;
    }

    public int times(int a, int b) {
        return a * b;
    }

    public int solver() {
        // (10 + 5) * 4 - 20 / 2 = 50
        return dif(times(add(10, 5), 4), div(20, 2));
        // (30 - 10) * 3 + 40 / 5 = 68
        return add(times(dif(30, 10), 3), div(40, 5));
    }
}