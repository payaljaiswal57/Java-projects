import java.util.Scanner;

public class RestroManagement {
public static void main(String[] args) {
 Scanner sc=new Scanner(System.in);
 
 int ch=0;
 int order=0;
 int qnty=0;
 int count=0;
 int totalprice=0;
 String[] food= {"Truffle Mushroom Risotto","Creamy Alfredo Pasta","Mediterranean Veggie Pizza","Belgian Chocolate Lava Cake","Classic Tiramisu","Blueberry Cheesecake"};
 int[] price= {450,600,550,150,200,250};
 int[] nooforder = new int[food.length];
 while(ch!=6) {
  System.out.println("======RESTAURANT MANAGEMENT======");
  System.out.println("1. Display Food Menu");
  System.out.println("2. Place Food Order");
  System.out.println("3. Calculate Total Bill");
  System.out.println("4. Apply Discount");
  System.out.println("5. Cancel Order");
  System.out.println("6. Exit");
  System.out.println("Enter Your Choice:");
  ch=sc.nextInt();
 switch(ch) {
 case 1:for(int i=0;i<food.length;i++) {
  System.out.println((i+1)+". "+food[i]+".....  Rs."+price[i]);
  
 }
 break;
 case 2:System.out.println("Enter Serial Number Of The Dish To Place Order:");
 order=sc.nextInt();
      System.out.println("Enter Quantity Of The Dish To Order:");
 qnty=sc.nextInt();
            
 if(order>=1 && order<=6) {
  if(qnty > 0) {
    nooforder[order-1] += qnty;
    totalprice += price[order-1] * qnty;

 System.out.println("Order Placed Successfully!");}
 else
  System.out.println("Invalid Choice!");
 }
 break;
 case 3:if(order==0) {
  System.out.println("No Order Placed!");
 }
 else {
  System.out.println("======= BILL DETAILS =======");
    for(int i=0; i<food.length; i++) {
       if(nooforder[i] > 0) {
          System.out.println("Dish: " + food[i]);
          System.out.println("Quantity: " + nooforder[i]);
          System.out.println("Price: Rs." + price[i]);
          System.out.println("Subtotal: Rs." + (price[i] * nooforder[i]));
          System.out.println("---------------------------");
 }
 }
 }
     System.out.println("Total Amount: Rs." + totalprice);
     System.out.println("============================");
 break;
 case 4:if(totalprice>=1000) {
  System.out.println("Discount : -Rs.100");
  System.out.println("Discounted Price: "+(totalprice-100));
 }
 else {
  System.out.println("Place order worth Rs.1000 to Claim Discount");
 }
 break;
 case 5: order = 0;
         qnty = 0;
         totalprice = 0;
         for(int i=0; i<nooforder.length; i++) {
         nooforder[i] = 0;
    }
    System.out.println("Order Cancelled!");
 break;
 case 6:System.out.println("Thank You For Visiting!");
 break;
 default:System.out.println("Invalid choice!");
 }

 }
}
}
