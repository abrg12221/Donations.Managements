/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package donations.managements;

public class donor extends account_holder {
    private double totaldonated;

    public donor(String name, int id) {
        super(name, id);
        this.totaldonated = 0.0;
    }
    public void donate(double amount){
    if (amount > 0){
    this.totaldonated += amount;
        System.out.println(super.getName() + " donatd "+amount+" YER");
    }
    }
    @Override
    public void screen(){
        
        System.out.println("------------------------------------------------------");
        System.out.println("Doner details: ");
        System.out.println("Name: "+super.getName());
        System.out.println("ID: "+super.getId());
        System.out.println("Total amout of donated: "+ this.totaldonated + "YER");
         System.out.println("Thank you for yor particepatuin +_+");
        System.out.println("------------------------------------------------------");
    }
}
