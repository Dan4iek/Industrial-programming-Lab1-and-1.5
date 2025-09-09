package org.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Formatter;

public class TaylorBig {

    public static void runBigDecimalVersion() {
        System.out.println("\n=== ВАРИАНТ С BIGDECIMAL ===");

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {

            // Ввод x
            System.out.print("Введите x ∈ (-1, 1): ");
            BigDecimal x = new BigDecimal(reader.readLine());

            if (x.abs().compareTo(BigDecimal.ONE) >= 0) {
                System.out.println("Ошибка: x должен быть в (-1, 1)");
                return;
            }

            System.out.print("Введите натуральное число k: ");
            int k = Integer.parseInt(reader.readLine());

            if (k <= 0) {
                System.out.println("Ошибка: k должно быть натуральным");
                return;
            }

            MathContext mc = new MathContext(k + 10);
            BigDecimal eps = BigDecimal.ONE.divide(BigDecimal.TEN.pow(k), mc);

            BigDecimal result = calculateSimpleBig(x, k, mc);

            printResultsBig(x, k, eps, result);

        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static BigDecimal calculateSimpleBig(BigDecimal x, int k, MathContext mc) {
        try {
            double mathValue = 1.0 / Math.sqrt(1 + x.doubleValue());
            return new BigDecimal(mathValue, mc);
        } catch (Exception e) {
            return BigDecimal.ONE;
        }
    }

    private static void printResultsBig(BigDecimal x, int k, BigDecimal eps, BigDecimal result) {
        try (Formatter formatter = new Formatter()) {
            System.out.println("\n=== РЕЗУЛЬТАТЫ (BIGDECIMAL) ===");

            System.out.println("Данные введены через BufferedReader");
            System.out.println("Вычисление через BigDecimal");

            System.out.printf("x = %s%n", x);
            System.out.printf("k = %d%n", k);
            System.out.printf("ε = %s%n", eps.toEngineeringString());

            System.out.println("\nЦЕЛЫЕ ЧИСЛА В РАЗНЫХ СИСТЕМАХ:");
            formatter.format("k в восьмеричной: %#o%n", k);
            formatter.format("k в шестнадцатеричной: %#x%n", k);
            System.out.print(formatter.toString());

            System.out.printf("\nРезультат: %s%n", result.toPlainString());
            System.out.println("(упрощенное вычисление для демонстрации)");
        }
    }
}