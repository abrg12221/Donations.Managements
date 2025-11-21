/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package donations.managements;
public class reciver extends account_holder {
    private String reesen;
    private double amout_of_money;
    private String email;

    public reciver(String name, int id , String reesen, double amout_of_money,String email) {
        super(name, id);
        this.reesen = reesen;
        this.amout_of_money = amout_of_money;
        this.email = email;
    }
    
    public void donate_reciver(double amount){
    if (amount > 0){
    this.amout_of_money -= amount;
    if (this.amout_of_money < 0){
    this.amout_of_money = 0;
    }
        System.out.println("Recived amout donate "+ amount +"YER");
    }
    }
    
    @Override
   public void screen(){
        System.out.println("------------------------------------------------------");
        System.out.println("Doner details: ");
        System.out.println("Name: "+super.getName());
        System.out.println("Email:  "+email);
        System.out.println("resen of money: "+reesen);
        System.out.println("The money needed for "+reesen+" is "+ this.amout_of_money + "YER");
        System.out.println("We will review your order and we will send you back email");
        System.out.println("Thank you for yor particepatuin +_+");
        System.out.println("------------------------------------------------------");
    }
}
