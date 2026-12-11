import java.util.Scanner;
public class RandHassan_NaliMusaab {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int[] idNumber = new int[5];
        int count=0;
        int userChoicee;

        System.out.println("-Welcome to Book ID program-");

        do {

            System.out.println("\n 1) Add an ID Number" +
                    "\n 2) Check Total Elements " +
                    "\n 3) Sort in Ascending" +
                    "\n 4) Sort in Descending" +
                    "\n 5) Binary Search" +
                    "\n 6) Linear Search" +
                    "\n 7) Check Book ID numbers" +
                    "\n 0) Exit " );

            System.out.println();
            System.out.print("What would you like to do: ");


            while (!scanner.hasNextInt()) {
                scanner.nextLine();
                System.out.print("Please choose a number from the options: ");
            }
            userChoicee = scanner.nextInt();
            scanner.nextLine();


            if (userChoicee == 1) {
                count = addIdNumberOption(scanner, idNumber, count);
            } else if(userChoicee == 2){
                totalElements(idNumber,count);
            } else if(userChoicee == 3) {
                sortAscendingOption(idNumber,count);
            } else if(userChoicee == 4){
                sortDescendingOption(idNumber,count);
            } else if(userChoicee == 5) {
                binarySearchOption(scanner, idNumber, count);
            } else if(userChoicee==6){
                linearSearchOption(scanner, idNumber, count);
            } else if(userChoicee==7) {
                checkIdNumberOption(idNumber,count);
            } else if(userChoicee==0) {
                System.out.println("hello :)");
            } else{
                System.out.println("Please choose one of the options!!");
            }
        }
        while (userChoicee!=0);
    }

    public static void ascendingBubbleSort(int[] idNumber,int count){
        for(int outterLoop=0; outterLoop < count-1; outterLoop++){
            for(int innerLoop =0; innerLoop < count-1-outterLoop; innerLoop++){
                if(idNumber[innerLoop] > idNumber[innerLoop+1]){
                    int temp = idNumber[innerLoop];

                    idNumber[innerLoop]=idNumber[innerLoop+1];
                    idNumber[innerLoop+1]= temp;
                }
            }
        }
    }
    public static void descendBubbleSort(int[] idNumber,int count){
        for(int outterLoop=0; outterLoop < count-1; outterLoop++){
            for(int innerLoop =0; innerLoop < count-1-outterLoop; innerLoop++){
                if(idNumber[innerLoop] < idNumber[innerLoop+1]){
                    int temp = idNumber[innerLoop];

                    idNumber[innerLoop]=idNumber[innerLoop+1];
                    idNumber[innerLoop+1]= temp;
                }
            }
        }
    }
    public static int binarySearch(int[] idNumber, int binaryTarget, int count){
        int low =0;
        int high =count-1;

        while(low <= high){
            int mid = low + (high-low)/2;

            if(idNumber[mid] == binaryTarget){
                return mid;
            }else if(idNumber[mid] < binaryTarget){
                low = mid+1;
            }else{
                high = mid-1;
            }
        }
        return -1;
    }
    public static int linearSearch(int[] idNumber,int linearTarget,int count ){
        for(int linear=0; linear < count; linear++){
            if(idNumber[linear] == linearTarget){
                return linear;
            }
        }
        return -1;
    }

    //User choice options logics
    public static int addIdNumberOption(Scanner scanner, int[] idNumber, int count){

    if (count == idNumber.length) {
        System.out.println("-Book ID list is full!!-");
    } else {
        int spacesLeft = idNumber.length - count;
        int howMany = 0;


        while (howMany < 1 || howMany > spacesLeft) {
            System.out.print("How many Book ID's would you like to add? (1-" + spacesLeft + "): ");

            while (!scanner.hasNextInt()) {
                scanner.nextLine();
                System.out.print("Please enter a valid number: ");
            }

            howMany = scanner.nextInt();
            scanner.nextLine();

            if (howMany < 1 || howMany > spacesLeft) {
                System.out.println("Please enter a number from 1 to " + spacesLeft + "!!");
            }
        }
        int added = 0;

        while (added < howMany) {
            System.out.print("-Enter Book number " + (count + 1) + " ID " + ": ");

            while (!scanner.hasNextInt()) {
                scanner.nextLine();
                System.out.print("Please enter a valid number: ");
            }

            int newId = scanner.nextInt();
            scanner.nextLine();

            if (newId < 0) {
                System.out.println("Book ID Number cannot be negative!!");
            } else if (newId == 0) {
                System.out.println("Book ID Number cannot be zero!!");
            } else if (linearSearch(idNumber, newId, count) != -1) {
                System.out.println("Book ID Number already exists!!");
            } else {
                idNumber[count] = newId;
                count++;
                added++;
                System.out.println("ID number " + count + " added");
            }
        }
    }
    return count;
}
    public static void totalElements(int[] idNumber, int count){
        System.out.println();
    System.out.println("-------------CHECK ELEMENTS-------------");
    System.out.println("Total elements: " + (count));
    System.out.println("Spaces left: " + (idNumber.length - count));
    System.out.println("----------------------------------------");
}
    public static void sortAscendingOption(int[] idNumber, int count) {
    System.out.println();
    if(isEmpty(count)){
        System.out.println("Please enter some Book ID numbers first!!");
    }else {
        System.out.println("--------ASCENDING SORT--------");
        ascendingBubbleSort(idNumber,count);
        displayIdNumber(idNumber,count);
        System.out.println("------------------------------");

    }
}
    public static void sortDescendingOption(int[] idNumber, int count){
    System.out.println();
    if(isEmpty(count)){
        System.out.println("Please enter some Book ID numbers first!!");
    }else {
        System.out.println("--------DESCENDING SORT--------");
        descendBubbleSort(idNumber,count);
        displayIdNumber(idNumber,count);
        System.out.println("-------------------------------");
    }
}
    public static void binarySearchOption(Scanner scanner, int[] idNumber, int count){
    System.out.println();
    if (isEmpty(count)) {
        System.out.println("Please enter some Book ID numbers first!!");
    } else {
        System.out.println();
        System.out.println("----------------------BINARY SEARCH----------------------");
        ascendingBubbleSort(idNumber,count);
        System.out.print("Here are the numbers that you entered: ");
        displayIdNumber(idNumber, count);
        System.out.print("-Which Book ID number you want to search for?: ");
        while (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.print("Please choose a valid ID number!!: ");
            System.out.println("---------------------------------------------------------");
        }
        int binaryUserChoice = scanner.nextInt();
        scanner.nextLine();
        int binaryIndex = binarySearch(idNumber, binaryUserChoice,count);

        if (binaryIndex != -1) {
            System.out.println("Book ID number " + binaryUserChoice + " found at index : " + binaryIndex);
            System.out.println("---------------------------------------------------------");

        } else {
            System.out.println("Book ID Number not found!!");
            System.out.println("---------------------------------------------------------");

        }
    }
}
    public static void linearSearchOption(Scanner scanner, int[]idNumber, int count){
    System.out.println();
    if(isEmpty(count)){
        System.out.println("Please enter some Book ID numbers first!!");
    }else {
        System.out.println("----------------------LINEAR SEARCH----------------------");
        System.out.print("Here are the numbers that you entered: ");
        displayIdNumber(idNumber, count);
        System.out.print("-Which Book ID number you want to search for?: ");
        while (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.print("Please choose a valid ID number!!: ");
            System.out.println("---------------------------------------------------------");

        }
        int linearUserChoice = scanner.nextInt();
        scanner.nextLine();
        int linearIndex = linearSearch(idNumber, linearUserChoice, count);
        if (linearIndex != -1) {

            System.out.println("Book ID number " + linearUserChoice + " found at index : " + linearIndex);
            System.out.println("---------------------------------------------------------");
        } else {
            System.out.println("ID number was not found!!");
            System.out.println("---------------------------------------------------------");

        }
    }
}
    public static void checkIdNumberOption(int[] idNumber, int count){
    System.out.println();
    if (isEmpty(count)) {
        System.out.println("Please enter some Book ID numbers first!!");
    } else {
        System.out.println();
        System.out.println("----------CURRENT BOOK ID NUMBERS CHECK----------");
        displayIdNumber(idNumber, count);
        System.out.println("-------------------------------------------");

    }
}

    //Helper methods
    public static void displayIdNumber(int[] idNumber,int count) {
    for (int i = 0; i < count; i++) {
        System.out.print(" " + idNumber[i]);
    }
    System.out.println();
}
    public static boolean isEmpty(int count){
    return count == 0;
}
}

/*Reflection Comments
*
* 1) The most challenging part of implementing the array was adding the values to the array when the
* user entered them because it required manyyyy validations and ihad to use new variables to
* temporarily store the values in them and then doing validatios on them
*
* 2) Linear search doesnt require sorted array values but binary
* search require sorted array values or may return incorrect results or fail to find an existing value
* and for my program linear search is much easier because our array holds only 5 book ID's
* but regardless iused both of them because
* the requirements say that ihave to use both of them.
*
* 3) i used bubblesort for my program because its easier to manage and the system requires
* ascending values and descending when using bubblesort doing that it is so easy all ihad to do
* was flip a condition sign (< >).
*
* 4) while doing this assignment ilearned using many methods and connecting them together
* and handling with many manyyy validating conditions for systems and critical thinking
* i enjoyed doing this assignment because ilearned and implemented all of the topics that weve
* covered so far.
* --------------------
*
* 1)I mainly use claude for studying and implementing codes.
*
* 2)I asked claude for explanations and examples for what ishould use
* as all of it is in the video file.
*
* 3) Claude assisted me by giving me examples and themes which igot my menu theme from claude
* (Book ID Program) and explaining binary search bubblesort topics which made the program
* much easier to do.
* ____________________
*
* -Anotherthing iwant to mention is ilearned alot of things from (BroCode) on Youtube for example
* the validating for checking user inputing characters instead of numbers ilearned this from BroCode and
* many more things in the system
*/




