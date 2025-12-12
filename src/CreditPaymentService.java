public class CreditPaymentService {
    /**
     * Рассчитывает ежемесячный аннуитетный платеж.
     * @param loanAmount Сумма кредита (руб.).
     * @param termInMonths Срок кредита (месяцев).
     * @param annualRate Годовая процентная ставка (%).
     * @return Ежемесячный платеж (руб., округленный до целого).
     */
    public int calculate(int loanAmount, int termInMonths, double annualRate) {
        // 1. Расчет месячной процентной ставки (i)
        // i = (Годовая ставка / 12) / 100
        double monthlyRate = annualRate / 12 / 100;

        // 2. Расчет коэффициента аннуитета (K)
        // K = [ i * (1 + i)^n ] / [ (1 + i)^n - 1 ]
        double power = Math.pow(1 + monthlyRate, termInMonths);
        double annuityCoefficient = (monthlyRate * power) / (power - 1);

        // 3. Расчет ежемесячного платежа (P)
        // P = S * K
        double monthlyPayment = loanAmount * annuityCoefficient;

        // 4. Округление до целого числа (так как платежи обычно округляются)
        return (int) Math.round(monthlyPayment);
    }
}