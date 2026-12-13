import java.math.BigInteger;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        int n = 3;
        System.out.println("N = " + n);

        String[] results = new String[5];
        Runnable task1 = () -> results[0] = countPrimes(n);
        Runnable task2 = () -> results[1] = countMultiples(n);
        Runnable task3 = () -> results[2] = sumSquares(n);
        Runnable task4 = () -> results[3] = countDigit(n);
        Runnable task5 = () -> results[4] = countByDigitSum(n);

        // Последовательно
        System.out.println("Последовательное выполнение:");
        long start = System.nanoTime();

        task1.run();
        task2.run();
        task3.run();
        task4.run();
        task5.run();

        long sequentialTime = System.nanoTime() - start;
        printResults(results);

        Thread thread1 = new Thread(task1, "Поток 1");
        Thread thread2 = new Thread(task2, "Поток 2");
        Thread thread3 = new Thread(task3, "Поток 3");
        Thread thread4 = new Thread(task4, "Поток 4");
        Thread thread5 = new Thread(task5, "Поток 5");

        // Запускаем все потоки
        System.out.println("\nПараллельное выполнение:");
        start = System.nanoTime();

        thread1.start();
        thread2.start();
        thread3.start();
        thread4.start();
        thread5.start();

        // Ждем завершения всех потоков
        thread1.join();
        thread2.join();
        thread3.join();
        thread4.join();
        thread5.join();

        long parallelTime = System.nanoTime() - start;
        printResults(results);

        // Сравниваем время выполнения
        double speedup = (double) sequentialTime / parallelTime;

        System.out.println("\nВариант: " + n);
        System.out.printf("Последовательное выполнение: %.3f мс%n", sequentialTime / 1000000.0);
        System.out.printf("Параллельное выполнение: %.3f мс%n", parallelTime / 1000000.0);
        System.out.printf("Ускорение: %.2f раза%n", speedup);
    }

    private static void printResults(String[] results) {
        for (int i = 0; i < results.length; i++) {
            System.out.println("Задача " + (i + 1) + ": " + results[i]);
        }
    }

    // Поток 1: количество и наибольшее простое число
    private static String countPrimes(int n) {
        int limit = 300000 + n * 20000;
        int count = 0;
        int largest = 0;

        for (int number = 2; number <= limit; number++) {
            if (isPrime(number)) {
                count++;
                largest = number;
            }
        }

        return "количество простых чисел = " + count
                + ", наибольшее простое число = " + largest;
    }

    private static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }

        for (int divisor = 2; divisor <= number / divisor; divisor++) {
            if (number % divisor == 0) {
                return false;
            }
        }

        return true;
    }

    // Поток 2: количество и сумма чисел по условию делимости
    private static String countMultiples(int n) {
        int limit = 500000 + n * 100000;
        int count = 0;
        long sum = 0;

        for (int number = 1; number <= limit; number++) {
            if (number % (n + 2) == 0 && number % (n + 3) != 0) {
                count++;
                sum += number;
            }
        }

        return "количество чисел = " + count + ", сумма = " + sum;
    }

    // Поток 3: сумма квадратов
    private static String sumSquares(int n) {
        long m = 10000000L + n * 200000L;
        BigInteger value = BigInteger.valueOf(m);

        // Сумма квадратов: M * (M + 1) * (2 * M + 1) / 6
        BigInteger sum = value.multiply(value.add(BigInteger.ONE));
        sum = sum.multiply(BigInteger.valueOf(2 * m + 1));
        sum = sum.divide(BigInteger.valueOf(6));

        return "сумма квадратов = " + sum;
    }

    // Поток 4: количество вхождений заданной цифры
    private static String countDigit(int n) {
        int limit = 2000000 + n * 50000;
        int digit = n % 10;
        long count = 0;

        for (int number = 1; number <= limit; number++) {
            int value = number;

            while (value > 0) {
                if (value % 10 == digit) {
                    count++;
                }
                value /= 10;
            }
        }

        return "количество вхождений цифры " + digit + " = " + count;
    }

    // Поток 5: поиск чисел по сумме цифр
    private static String countByDigitSum(int n) {
        int limit = 100000 + n * 30000;
        int divisor = n % 5 + 2;
        int count = 0;
        int first = 0;
        int last = 0;

        for (int number = 1; number <= limit; number++) {
            int value = number;
            int sum = 0;

            while (value > 0) {
                sum += value % 10;
                value /= 10;
            }

            if (sum % divisor == 0) {
                if (count == 0) {
                    first = number;
                }
                count++;
                last = number;
            }
        }

        return "количество чисел = " + count
                + ", первое число = " + first + ", последнее число = " + last;
    }
}
