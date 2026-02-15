import java.util.Scanner;
public class grade {
    public static void main(String[]arg){
        Scanner scan = new Scanner(System.in);
        int choice;
 
        do{
            System.out.println("\n---- STUDENT GRADE SYSTEM ----");
            System.out.println("1:enter mark:");
            System.out.println("2:exit");

            System.out.println("enter your choice:");
            choice = scan.nextInt();

            switch(choice){
                case 1:
                    System.out.print("enter your mark:");
                    int mark = scan.nextInt();

                    if(mark<0 || mark>100){
                       System.out.print("mark is invslid"); 
                    //    break;
                    }
                        
                    else if(mark>=90){
                        System.out.print("grade A");
                    }
                    
                    else if(mark>=80)
                        {System.out.print("Grade B");
                }
                    else if(mark>=70)
                        {System.out.print("Grade C");
                }
                    else if(mark>=60)
                        {
                          System.out.print("Grade D");
                        }
                    else{
                        System.out.println("fail");
                    
                    
                    }
                    break;
                    
                case 2:
                    System.out.println("thankyou");
                    break; 
                default:
                    System.out.print("invalid choice");     

            }
            

            

        }
        while(choice!=2);
        scan.close();


    }
    
}
