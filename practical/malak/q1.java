/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package malak;




public class q1 {

   
    private String invoiceID;
    private double discount;
    private double totalInvoice;

    
    public q1(String invoiceID, double discount, double totalInvoice) {
        this.invoiceID = invoiceID;
        this.discount = discount;
        this.totalInvoice = totalInvoice;
    }

   
    public q1() {
        invoiceID = "1";
        discount = 2.5;
        totalInvoice = 100;
    }


    public String getInvoiceID() {
        return invoiceID;
    }

    public double getDiscount() {
        return discount;
    }

    public double getTotalInvoice() {
        return totalInvoice;
    }


    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public void setTotalInvoice(double totalInvoice) {
        this.totalInvoice = totalInvoice;
    }


    public double calculateDiscountPrice() {
        return totalInvoice - (totalInvoice * discount / 100);
    }

    public static void main(String[] args) {

       
        q1  inv = new q1();

      
        System.out.println("Invoice ID: " + inv.getInvoiceID());
        System.out.println("Old Discount: " + inv.getDiscount() + "%");
        System.out.println("Old Invoice Price: " + inv.getTotalInvoice());

      
        inv.setDiscount(5.5);
        inv.setTotalInvoice(200);

 
        System.out.println("\nNew Discount: " + inv.getDiscount() + "%");
        System.out.println("New Invoice Price: " + inv.getTotalInvoice());

 
        System.out.println("Price After Discount: " + inv.calculateDiscountPrice());
    }
}
