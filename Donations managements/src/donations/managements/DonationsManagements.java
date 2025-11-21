/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package donations.managements;
import java.util.Scanner;
public class DonationsManagements {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        account_holder user = null;
        System.out.println("<------- Donations Managements ------>");
        System.out.println("choose one of the following: \n 1. Donor \n 2. Reciver");
        System.out.println("---->");
        int choice = input.nextInt();
        input.nextLine();
        
        System.out.println("------------------------------------------------------");
        if(choice == 1){
            System.out.println("Donor Details: ");
        System.out.println("Donor Name: ");
        String donor_name = input.nextLine();
        System.out.println("Donor ID: ");
        int donor_id = input.nextInt();
        input.nextLine();
        donor donor1 = new donor(donor_name, donor_id);
         System.out.println("Enter the amout of donation "+ donor_name +" in YER:");
        double amounts = input.nextDouble();
        input.nextLine();
        donor1.donate(amounts);
         account_holder user1 = donor1;
         user = donor1;
        }
        
        else if (choice == 2){
        System.out.println("Enter reciver details: ");
        System.out.println("Enter reciver name: ");
        String reciver_name = input.nextLine();
        System.out.println("Reciver ID: ");
        int reciver_id = input.nextInt();
        input.nextLine();
            System.out.println("Enter your email adress");
            String gmail = input.nextLine();
        System.out.println("The resson of donations: ");
        String resson = input.nextLine();
        System.out.println("How much do you need money in (YER): ");
        double amount_needed = input.nextDouble();
        input.nextLine();
        
        reciver reciver1 = new reciver(reciver_name, reciver_id,resson,amount_needed, gmail);
        System.out.println("Has any donation recived yet? (Enter 0 if not)");
        double recived = input.nextDouble();
        input.nextLine();
        reciver1.donate_reciver(recived);
        user = reciver1;
        }
        else {
            System.out.println("invalid choice! please enter 1 or 2. ");
        }
        
        System.out.println("------------------------------------------------------");
        
        if (user != null) {
            System.out.println("Your account Details: ");
            user.screen();
        }
        System.out.println("------------------------------------------------------");
        input.close();
    }
}
