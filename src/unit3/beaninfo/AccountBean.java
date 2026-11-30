package unit3.beaninfo;

import java.io.Serializable;

public class AccountBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private String accountNumber;
    private double balance;
    private String internalAuditCode; // Intentionally hidden from BeanInfo

    public AccountBean() {
        this.accountNumber = "AC-000";
        this.balance = 0.0;
        this.internalAuditCode = "AUD-999";
    }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }

    public String getInternalAuditCode() { return internalAuditCode; }
    public void setInternalAuditCode(String internalAuditCode) { this.internalAuditCode = internalAuditCode; }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }
}
