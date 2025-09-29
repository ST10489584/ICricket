import java.util.Scanner;

public class RunApplication {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        //Getting the input from user 
        System.out.print("Enter the cricketer name: ");
        String batsmanName = input.nextLine();
        System.out.print("Enter the stadium: ");
        String stadiumName = input.nextLine();
        System.out.print("Enter the total runs scored by " + batsmanName + " at " + stadiumName + ": ");

        int runsScored = input.nextInt();

        //Creating object for CricketRunsScored 
        CricketRunsScored cricketer = new CricketRunsScored(batsmanName, stadiumName, runsScored);

        //Printing the report 
        cricketer.printReport();
        input.close();

    }

}
