package unit3.advantages;

import java.io.Serializable;

public class TaxCalculatorBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private double baseAmount;
    private double taxRatePercent; // e.g., 13.0 for 13%

    public TaxCalculatorBean() {
        this.baseAmount = 0.0;
        this.taxRatePercent = 0.0;
    }

    public double getBaseAmount() {
        return baseAmount;
    }

    public void setBaseAmount(double baseAmount) {
        this.baseAmount = baseAmount;
    }

    public double getTaxRatePercent() {
        return taxRatePercent;
    }

    public void setTaxRatePercent(double taxRatePercent) {
        this.taxRatePercent = taxRatePercent;
    }

    // Read-only derived property (getter exists, no setter)
    public double getTaxAmount() {
        return (baseAmount * taxRatePercent) / 100.0;
    }

    // Read-only derived property
    public double getTotalAmount() {
        return baseAmount + getTaxAmount();
    }
}
