import java.util.Scanner;
public class ResturantMenu{
public static void main(String[] args) {

            Scanner scanner = new Scanner(System.in);

            String[] menuItems = {"Pizza","Burger","Soup","Shawarma","Cookedrice"};
            int[] price = {8000,6000,500,1000,9000};
            String foodChoice;
            int quantity;
            int total =0;
            boolean orderAgain = true;
            String answer= "";
            int foundIndex = -1;
            int itemCount = 0;


            //a while loop so the customer can order again!
            while(orderAgain) {
                System.out.println("How many different items are you going to order Sir/Madam: ");

                //User choosing the food!
                while (!scanner.hasNextInt()) {
                    System.out.println("Please choose a number!");
                    scanner.nextLine();
                    }
                    itemCount = scanner.nextInt();
                    scanner.nextLine();



                    if (itemCount < 0 || itemCount == 0) {
                        System.out.println("Please choose an existing number!");
                        continue;
                    }

                    for (int i = 0; i < itemCount; i++) {
                        foundIndex = -1;
                        while (foundIndex == -1) {

                            System.out.println("What would you like to order? " +
                                    "(Pizza, Burger, Shawarma, Soup, CookedRice)");
                            foodChoice = scanner.nextLine().toLowerCase();


                            for (int j = 0; j < menuItems.length; j++) {

                                if (menuItems[j].equalsIgnoreCase(foodChoice)) {
                                    foundIndex = j;
                                }
                            }
                            if (foundIndex == -1) {
                                System.out.println("Please choose an item in the menu!");
                                continue;
                            }

                            System.out.print("How many " + foodChoice + "s" + " would you like to order?: ");
                            while(!scanner.hasNextInt()) {
                                System.out.println("Please choose a number!");
                                scanner.nextLine();
                            }
                            quantity = scanner.nextInt();
                            scanner.nextLine();
                            total = total + (quantity * price[foundIndex]);

                        }
                    }


                System.out.println("Your order is getting ready your total is " + total + " Iqd");
                System.out.print("Anything else?: ");

                answer = scanner.nextLine().toLowerCase();

                while (!answer.equals("yes") && !answer.equals("no")) {
                    System.out.println("Choose yes or no!");
                    System.out.print("Anything else?: ");
                    answer = scanner.nextLine().toLowerCase();
                }

                if (answer.equals("yes")) {
                    orderAgain = true;
                } else if (answer.equals("no")) {
                    orderAgain = false;
                    System.out.println("Thank you for ordering your food is on the way.");
                }




            }

        }
    }