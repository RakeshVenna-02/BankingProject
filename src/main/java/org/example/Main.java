package org.example;

import org.example.Bankingproject.Account;
import org.example.Bankingproject.Transaction;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Account a = new Account();
        Scanner sc = new Scanner(System.in);
        a.GenerateOtp();
        System.out.println("Enter OTP For Deposit:");
        String otp = sc.nextLine();
        a.Deposit(10000, otp, "TNX001");
        a.TotalAmount();
        a.Withdraw(5000, otp, "TNX002");
        Transaction t = new Transaction();
        a.showTransactionHistory();
    }
}
