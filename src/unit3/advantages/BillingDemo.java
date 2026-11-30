package unit3.advantages;

public class BillingDemo {
    public static void main(String[] args) {
        TaxCalculatorBean calc = new TaxCalculatorBean();
        calc.setBaseAmount(1500.00);
        calc.setTaxRatePercent(13.0);

        System.out.printf("Base: %.2f | Tax: %.2f | Total: %.2f%n",
                calc.getBaseAmount(), calc.getTaxAmount(), calc.getTotalAmount());
    }
}
