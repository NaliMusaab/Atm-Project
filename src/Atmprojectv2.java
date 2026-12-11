import java.sql.SQLOutput;
import java.util.Scanner;
public class Atmprojectv2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double withdraw = 0;
        double deposit;
        double balance = 900;

        String passWord;
        String userName;
        String userChoice;
        Boolean isAuthenticated = false;


        for (int attempts = 1; attempts <= 3; attempts++) {

            System.out.println("please enter your username and password");
            System.out.print("Username: ");
            userName = scanner.nextLine();
            System.out.print("Password: ");
            passWord = scanner.nextLine();

            // Username and password checking

            if (userName.equals("Nali") && passWord.equals("Nali1976")) {

                isAuthenticated = true;

                System.out.println("Welcome back " + userName + '!');
                break;
            } else {
                System.out.println("Wrong username or password");
            }
        }

        if (!isAuthenticated) {
            System.out.println("Too many failed attempts, please try again later!");
            return;
        }

        System.out.print(" \nDeposit" +
                    " \nWithdraw" +
                    " \nCheck Balance" +
                    " \nExit" +
                    "\nWhat would you like to do? :");
            userChoice = scanner.nextLine().toLowerCase();

            //User choice

            if (userChoice.equals("deposit")) {
                System.out.print("How much would you like to deposit? :");
                deposit = scanner.nextDouble();
                System.out.println("You have successfully deposited " + deposit + "$s");
                balance = balance + deposit;
                System.out.println("Your new balance is " + balance + "$s");
            } else if (userChoice.equals("withdraw")) {
                System.out.print("How much would you like to withdraw? :");
                withdraw = scanner.nextDouble();
                if (withdraw >= 0) {
                    balance = balance - withdraw;
                    System.out.println("You have successfully withdrawed " + withdraw + "$s");
                    System.out.println("Your new balance is " + balance + "$s");
                } else {
                    System.out.println("Insufficient amount!");
                }
            } else if (userChoice.equals("check balance")) {
                System.out.println("Your balance is " + balance + "$s");
            } else if (userChoice.equals("exit")) {
                System.out.println("GoodBye!");
            } else {
                System.out.println("Please enter a valid choice!!");
            }


            scanner.close();
        }
    }


