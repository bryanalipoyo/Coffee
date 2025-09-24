
package main;

import config.config;
import java.util.Scanner;
import order.order;


public class main {
    
   
    
    public static Scanner input = new Scanner(System.in);
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        order add = new order();
        order view = new order();
        order update = new order();
        order delete = new order();
          
        System.out.println("WELCOME TO MY SYSTEM!");
        System.out.println("1. Add Order");
        System.out.println("2. View Order");
        System.out.println("3. Update Order");
        System.out.println("4. Delete Order");
        System.out.println("Choose Option:");
        
        int option = input.nextInt();
        
        
     
        
        switch(option){
            
            case 1:
                add.addOrder();
                break;
                
            case 2:
                view.viewOrder();
                break;
                
            case 3:
                 view.viewOrder();
                update.updateOrder();
                break;
                
             case 4:
                 view.viewOrder();
                 delete.deleteOrder();
                break;
              
            
            
            
            
            
        }
        
        
        
    }
}
