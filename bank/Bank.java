package bank;
import java.util.Scanner;

public class Bank {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        BankAccount[] account = new BankAccount[3];

        for (int i = 0; i < 3; i++) {
            System.out.println("Enter details for Account " + (i + 1) + ":");
            System.out.print("Enter Account Number: ");
            String accNo = console.nextLine();
            System.out.print("Enter Account Holder Name: ");
            String accName = console.nextLine();
            System.out.print("Enter Email: ");
            String email = console.nextLine();
            System.out.print("Enter Initial Balance: ");
            double balance = console.nextDouble();
            console.nextLine(); // consume newline
            account[i] = new BankAccount(accNo, accName, email, balance);
        }

        System.out.printf("%-10s %-15s %-20s %-25s %-10s%n", "Account", "Number", "Name", "Email", "Balance");
        System.out.println("---------------------------------------------------------------------------------------------");
        for (int i = 0; i < 3; i++) {
            System.out.printf("%-10d %-15s %-20s %-25s %-10.2f%n", (i + 1), account[i].getAccNo(), account[i].getAccName(), account[i].getEmail(), account[i].getBalance());
        }
        console.close();
    }
}
