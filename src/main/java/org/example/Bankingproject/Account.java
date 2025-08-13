package org.example.Bankingproject;

import java.time.LocalDateTime;
import java.util.*;

public class Account {
    long Amount;
    String currentotp;
    List<Transaction> history = new ArrayList<>();

    public Account(long Amount, String currentotp) {
        this.Amount = Amount;
        this.currentotp = currentotp;
    }

    public Account() {

    }

    public void GenerateOtp() {
        Random r = new Random();
        int otp = 100000 + r.nextInt(900000);
        currentotp = String.valueOf(otp);
        System.out.println("Generated Otp:" + currentotp);
    }

    public boolean verifyotp(String inputpassword) {
        return currentotp.equals(inputpassword);
    }

    public void Deposit(long Deposit, String Password, String transactionid) {
        if (verifyotp(Password)) {
            System.out.println("Access Granted: Correct Password");
            Amount += Deposit;
            System.out.println("Depositted Amount:" + Deposit);
            System.out.println("Money Deposited Successfully");
            System.out.println("New Balance:" + Amount);
            history.add(new Transaction(transactionid, "Deposit", Deposit, Amount, LocalDateTime.now()));
        } else {
            System.out.println("Access Denied: Wrong Password.....");
        }
    }

    public void Withdraw(long Withdraw, String Password, String transactionid) {
        if (verifyotp(Password)) {
            System.out.println("Access Granted: Correct Password");
            if (Withdraw > Amount) {
                System.out.println("Insufficient Amoount");
            } else {
                Amount -= Withdraw;
                System.out.println("Withdrawn Amount:" + Withdraw);
                System.out.println("Money Widrawn Successfully");
                System.out.println("New Balance:" + Amount);
                history.add(new Transaction(transactionid, "Withdrawn", Withdraw, Amount, LocalDateTime.now()));
            }
        } else {
            System.out.println("Access Deined : Wrong Pasword..");
        }
    }

    public void TotalAmount() {
        System.out.println("Current Balance:" + Amount);
    }

    public void showTransactionHistory() {
        System.out.println("Transaction history");
        for (Transaction t : history) {
            System.out.println(t);
        }
    }
}