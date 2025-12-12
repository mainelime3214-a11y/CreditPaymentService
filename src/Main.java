public class Main {
    public static void main(String[] args) {
        // ... (Код для Задания 1 и 2 остается)

        System.out.println("\n--- Задание 3: Кредитный Калькулятор ---");

        CreditPaymentService paymentService = new CreditPaymentService();
        int amount = 1_000_000;
        double rate = 9.99;

        int payment1 = paymentService.calculate(amount, 12, rate);
        System.out.println("Срок 12 мес. | Платеж: " + payment1 + " руб. (Ожидается 87377)");

        int payment2 = paymentService.calculate(amount, 24, rate);
        System.out.println("Срок 24 мес. | Платеж: " + payment2 + " руб. (Ожидается 45685)");

        int payment3 = paymentService.calculate(amount, 36, rate);
        System.out.println("Срок 36 мес. | Платеж: " + payment3 + " руб. (Ожидается 32262)");
    }
}