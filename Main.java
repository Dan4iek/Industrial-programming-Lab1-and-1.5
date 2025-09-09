package org.example;

import java.util.Scanner;
import java.util.Formatter;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== ЛАБОРАТОРНАЯ РАБОТА 1 ===");
        System.out.println("Вычисление ряда Тейлора для функции 1/√(1+x)");
        System.out.println("x ∈ (-1, 1)");
        System.out.println("ε = 10^(-k), где k - натуральное число");
        System.out.println("----------------------------------------");

        System.out.println("Выберите вариант реализации:");
        System.out.println("1 - Простые типы (double, Scanner)");
        System.out.println("2 - Большие числа (BigDecimal, BufferedReader)");

        Scanner scanner = new Scanner(System.in);
        int choice = scanner.nextInt();

        if (choice == 1) {
            runSimpleTypesVersion();
        } else if (choice == 2) {
            runBigDecimalVersion();
        } else {
            System.out.println("Неверный выбор. Завершение программы.");
        }

        scanner.close();
    }

    private static void runSimpleTypesVersion() {
        System.out.println("\n=== ВАРИАНТ С ПРОСТЫМИ ТИПАМИ ===");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите x ∈ (-1, 1): ");
        double x = scanner.nextDouble();
        if (Math.abs(x) >= 1) {
            System.out.println("Ошибка: x должен принадлежать интервалу (-1, 1)");
            return;
        }

        System.out.print("Введите натуральное число k: ");
        int k = scanner.nextInt();
        if (k <= 0) {
            System.out.println("Ошибка: k должно быть натуральным числом");
            return;
        }

        double eps = Math.pow(10, -k);


        double mathResult = calculateWithMath(x);
        double taylorResult = calculateTaylorSeries(x, eps);


        printResults(x, k, eps, mathResult, taylorResult);

        scanner.close();
    }

    private static void runBigDecimalVersion() {
        TaylorBig.runBigDecimalVersion();
    }

    public static double calculateWithMath(double x) {
        return 1.0 / Math.sqrt(1 + x);
    }


    public static double calculateTaylorSeries(double x, double eps) {
        double result = 1.0;
        double term;
        int n = 1;
        int iteration = 0;

        System.out.println("\nВычисление ряда Тейлора:");
        System.out.printf("%-5s %-15s %-15s%n", "n", "Слагаемое", "Текущая сумма");
        System.out.printf("%-5d %-15.6f %-15.6f%n", 0, 1.0, result);

        do {

            double coefficient = 1.0;
            for (int i = 1; i <= n; i++) {
                coefficient *= (2.0 * i - 1) / (2.0 * i);
            }

            term = Math.pow(-1, n) * coefficient * Math.pow(x, n);
            result += term;

            System.out.printf("%-5d %-15.6e %-15.6f%n", n, term, result);

            n++;
            iteration++;

            if (iteration > 1000) {
                System.out.println("Превышено максимальное количество итераций");
                break;
            }

        } while (Math.abs(term) > eps);

        System.out.println("Вычисление завершено за " + iteration + " итераций");
        return result;
    }

    private static void printResults(double x, int k, double eps, double mathResult, double taylorResult) {
        try (Formatter formatter = new Formatter()) {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("РЕЗУЛЬТАТЫ ВЫЧИСЛЕНИЙ");
            System.out.println("=".repeat(50));

            System.out.printf("x = %.6f%n", x);
            System.out.printf("k = %d%n", k);
            System.out.printf("ε = 10^(-%d) = %.2e%n", k, eps);

            System.out.println("-".repeat(50));

            System.out.println("ЦЕЛЫЕ ЧИСЛА В РАЗНЫХ СИСТЕМАХ СЧИСЛЕНИЯ:");
            formatter.format("k в восьмеричной системе: %#o%n", k);
            formatter.format("k в шестнадцатеричной системе: %#x%n", k);
            System.out.print(formatter.toString());

            System.out.println("-".repeat(50));

            System.out.println("РЕЗУЛЬТАТЫ ВЫЧИСЛЕНИЙ:");
            System.out.printf("Через Math.sqrt():    %+15." + (k + 1) + "f%n", mathResult);
            System.out.printf("Через ряд Тейлора:    %+15." + (k + 1) + "f%n", taylorResult);
            System.out.printf("Разница:              %+15.6e%n", mathResult - taylorResult);

            System.out.println("-".repeat(50));

            double error = Math.abs(mathResult - taylorResult);
            System.out.printf("Погрешность: %.6e%n", error);
            System.out.printf("Требуемая точность: %.6e%n", eps);

            if (error < eps) {
                System.out.println("✓ Точность достигнута!");
            } else {
                System.out.println("⚠ Точность не достигнута!");
            }
        }
    }
}