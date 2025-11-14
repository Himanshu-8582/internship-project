package models;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TransactionRecord {
    private int id;
    private String accNumber;
    private LocalDateTime ts;
    private String type;
    private BigDecimal amount;
    private BigDecimal balanceAfter;

    public TransactionRecord(int id, String accNumber, LocalDateTime ts, String type, BigDecimal amount, BigDecimal balanceAfter) {
        this.id = id;
        this.accNumber = accNumber;
        this.ts = ts;
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
    }

    public int getId(){ return id;}
    public String getAccNumber(){ return accNumber;}
    public LocalDateTime getTs(){ return ts;}
    public String getType(){ return type;}
    public BigDecimal getAmount(){ return amount;}
    public BigDecimal getBalanceAfter(){ return balanceAfter;}
}
