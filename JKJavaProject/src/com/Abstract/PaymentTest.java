//package com.Abstract;
//
//public class PaymentTest {
//
//	public static void main(String[] args) {
//
//        // Static method call using interface
//        Payment.paymentGuidelines();
//
//        System.out.println("---------------------------");
//        Payment p1 = new CreditCardPayment();
//        Payment p2 = new UpiPayment();
//        Payment p3 = new NetBankingPayment();
//        Payment p4 = new WalletPayment();
//
//        p1.pay(1000);
//        System.out.println(p1.generatereceipt());
//        System.out.println("---------------------------");
//
//        p2.pay(500);
//        System.out.println(p2.generatereceipt());
//        System.out.println("---------------------------");
//
//        p3.pay(800);
//        System.out.println(p3.generatereceipt());
//        System.out.println("---------------------------");
//
//        p4.pay(300);
//        System.out.println(p4.generatereceipt());
//
//
//	}
//}

package com.Abstract;

import java.util.Scanner;

public class PaymentTest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Static method call using interface
        Payment.paymentGuidelines();

        System.out.println("\nChoose Payment Method:");
        System.out.println("1. Credit Card");
        System.out.println("2. UPI");
        System.out.println("3. NetBanking");
        System.out.println("4. Wallet");

        int choice = sc.nextInt();

        // 🔥 Polymorphism reference
        Payment payment = null;

        switch(choice) {

        case 1:
            payment = new CreditCardPayment();
            break;

        case 2:
            payment = new UpiPayment();
            break;

        case 3:
            payment = new NetBankingPayment();
            break;

        case 4:
            payment = new WalletPayment();
            break;

        default:
            System.out.println("❌ Invalid Choice");
            return;
        }

        System.out.println("Enter Amount:");
        double amount = sc.nextDouble();

        // Pay process
        payment.pay(amount);

        System.out.println("\nDo you want refund?");
        System.out.println("1.Yes   2.No");
        int refundChoice = sc.nextInt();

        if(refundChoice == 1) {
            payment.refund(amount);
        }

        // Generate Receipt
        System.out.println("\n" + payment.generatereceipt());

        sc.close();
    }
}