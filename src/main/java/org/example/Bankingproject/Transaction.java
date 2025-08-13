package org.example.Bankingproject;

import java.time.LocalDateTime;


public class Transaction {
    String type;
    long Amount;
    LocalDateTime dateTime;
    long balanceAfterTransaction;
    String transactionId;

    public Transaction( String transactionId,String type,long amount, long balanceAfterTransaction, LocalDateTime dateTime) {
        Amount = amount;
        this.balanceAfterTransaction = balanceAfterTransaction;
        this.dateTime = dateTime;
        this.transactionId = transactionId;
        this.type = type;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "Amount=" + Amount +
                ", type='" + type + '\'' +
                ", dateTime=" + dateTime +
                ", balanceAfterTransaction=" + balanceAfterTransaction +
                ", transactionId='" + transactionId + '\'' +
                '}';
    }
    public Transaction( ) {
    }

}
