import java.util.Scanner;
public class AtmProject {

    static Scanner scanner = new Scanner(System.in);
    static double withdraw = 0;
    static double deposit;
    static double balance = 900;

    static String passWord;
    static String userName;
    static String userChoice;
    static Boolean isAuthenticated = false;

    public static void main(String[] args) {
        if (security() == true) {
            userchoice();
        }
    }
    static boolean security() {
        for (int attempts = 1; attempts <= 3; attempts++) {

            System.out.println("Enter your username and password");
            System.out.print("Username: ");
            userName = scanner.nextLine();
            System.out.print("Password: ");
            passWord = scanner.nextLine();
            if (userName.equals("nali") && passWord.equals("Nali1976")) {

                isAuthenticated = true;

                System.out.println();
                System.out.println("Welcome back " + userName + '!');
                return true;
            } else {
                System.out.println();
                System.out.println("Wrong username or password");
            }


        }
        System.out.println("Too many failed attempts, please try again later!");
        return false;
    }
    static void userchoice() {


        do {

            System.out.print(" \nDeposit" +
                    " \nWithdraw" +
                    " \nCheck Balance" +
                    " \nExit" +
                    "\nWhat would you like to do? :");
            userChoice = scanner.nextLine().toLowerCase();

            switch (userChoice) {

                case "deposit":
                    System.out.print("How much would you like to deposit? :");
                    deposit = scanner.nextDouble();
                    scanner.nextLine();
                    if(deposit<=0){
                        System.out.println();
                        System.out.println("Invalid number!!");
                        break;
                    }
                    else {
                        balance += deposit;
                        System.out.println("You have successfully deposited " + deposit + "$");
                        System.out.println("Your new balance is " + balance + "$");
                        System.out.println("What else would you like to do?");

                        break;
                    }

                case "withdraw":
                    System.out.print("How much would you like to withdraw? :");
                    withdraw = scanner.nextDouble();
                    scanner.nextLine();

                    if (withdraw > balance || withdraw<=0) {
                        System.out.println("Insufficient amount!!");
                        break;
                    }
                    else {
                        System.out.println();
                        balance -= withdraw;
                        System.out.println("You have successfully withdrew " + withdraw + "$");
                        System.out.println();
                        System.out.println("Your new balance is " + balance + "$");
                        System.out.println();
                        System.out.println("What else would you like to do?");

                    }
                    break;

                case "check balance":
                    System.out.println();
                    System.out.println("Your balance is " + balance + "$");
                    System.out.println();
                    System.out.println("What else would you like to do?");
                    break;

                case "exit":
                    break;

                default:
                    System.out.println("Invalid choice");

            }
        }
            while (!userChoice.equals("exit")) ;
            System.out.println("GoodBye!");



    }
}




