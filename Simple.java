import java.util.Scanner;

public class Simple {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Calculator cal = new Calculator();
        
        System.out.println("Добро пожаловать в калькулятор!");
        System.out.println("Выберите операцию:");
        System.out.println("1 - Сложение");
        System.out.println("2 - Вычитание");
        System.out.println("3 - Умножение");
        System.out.println("4 - Деление");
        
        int operation = in.nextInt();
        
        System.out.println("Введите первое число:");
        double num1 = in.nextDouble();
        System.out.println("Введите второе число:");
        double num2 = in.nextDouble();
        
        double result = 0;
        
        switch (operation) {
            case 1:
                result = cal.summary(num1, num2);
                System.out.println("Результат: " + result);
                break;
            case 2:
                result = cal.subtraction(num1, num2);
                System.out.println("Результат: " + result);
                break;
            case 3:
                result = cal.multiplication(num1, num2);
                System.out.println("Результат: " + result);
                break;
            case 4:
                result = cal.division(num1, num2);
                if (num2 != 0) { 
                    System.out.println("Результат: " + result);
                }
                break;
            default:
                System.out.println("Неверная операция!");
                break;
        }
        
        in.close();
    }
}

class Calculator {
    double summary(double a, double b) {
        return a + b;
    }

    double subtraction(double a, double b) {
        return a - b;
    }

    double multiplication(double a, double b) {
        return a * b;
    }

    double division(double a, double b) {
        if (b == 0) {
            System.out.println("Ошибка, деление на ноль!!!");
            return 0; 
        }
        return a / b;
    }
}