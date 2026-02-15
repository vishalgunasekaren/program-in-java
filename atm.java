// import java.util.Scanner;

// public class atm {
//     public static void main(String[]arg){
//         Scanner scan = new Scanner(System.in);
//         double balance = 1000;
        
//         int choice;
        
        

//         do{
//             System.out.println("menu");
//             System.out.println("check balance"); 
//             System.out.println("deposit");
//             System.out.println("widw");
//             System.out.println("exit");

//             System.out.print("enter your choice:");
//             choice = scan.nextInt();

//             switch(choice){
//                 case 1:
//                     System.out.println("your balance="+ balance);
//                     break;
//                 case 2:
//                     System.out.println("enter the amount of deposit:");
//                     double deposit = scan.nextDouble();
//                     balance+=deposit;
//                     System.out.println("your money is deposited");
//                     break;
//                 case 3:
//                     System.out.println("enter the amount of widedrow:");
//                     double widedrow = scan. nextDouble();
//                     if(widedrow<=balance){
//                         balance-=widedrow;
//                         System.out.println("collect your money");
//                         break;
                        

//                     }
//                     else{
//                         System.out.println("insufficent money");
//                         break;
//                     }
                    
//                 case 4:
//                     System.out.println("thank you");
//                     break; 
                    
//                 default:
//                     System.out.println("invalid choice");

                    
                        
                      
           
//                 }   

 
//         }
//         while(choice !=4);
//         scan.close();

//     }

    
// }

import java.util.Scanner;
class atm{
    public static void main(String[]arg){
        Scanner scan = new Scanner(System.in);

        System.out.println("menu");
        System.out.println("check balance");
        System.out.println("deposit");
        System.out.println("withdrow");
        System.out.println("exit");
        double balance = 1000;

        int choice;

        do{
            System.out.println("enter your choice:");
            choice = scan.nextInt();
            
            

            switch(choice){
                case 1:
                    System.out.println("your balance"+balance);
                    break;
                
                case 2:
                    System.out.print("enter the deposit amount:");
                    double amount = scan.nextDouble();
                    if(amount<=100){
                        System.out.println("invalid deposite amount");
                    }
                    if(amount>0){
                        System.out.println(balance+=amount);
                        System.out.println("your amount is deposited");
                        break;
                    }
                case 3:
                    System.out.println("enter your withdrow amount");
                    double withd = scan.nextDouble();
                    if(withd<=100){
                        System.out.println("enter withdrow is invalid");
                        break;
                    }
                    if(withd<balance){
                        System.out.println(balance-=withd);
                        System.out.println("collect your amount");   
                        
                    }
                    else{
                        System.out.print("insufficent balance");  
                    }
                    break;
                case 4:
                    System.out.println("exit");
                    break;    

                default:
                    System.out.println("invalid");    


                    
            }

           

        }
        while(choice!=4);
        scan.close();
    }

}