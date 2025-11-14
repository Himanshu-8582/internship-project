package models;

import java.math.BigDecimal;

public class Account {
    private int id;
    private String accNumber;
    private String holderName;
    private BigDecimal balance;

    public Account(int id, String accNumber, String holderName, BigDecimal balance) {
        this.id = id;
        this.accNumber = accNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    public int getId() { return id; }
    public String getAccNumber() { return accNumber; }
    public String getHolderName() { return holderName; }
    public BigDecimal getBalance() { return balance; }
}
