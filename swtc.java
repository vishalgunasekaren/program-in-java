import java.util.Scanner;
public class swtc{
    public static void main(String[]arg){
        Scanner scan = new Scanner(System.in);
        System.out.print("enter the number:");
        int ch = scan.nextInt();

        System.out.print("enter the first number:");
        double num1 = scan.nextDouble();
        System.out.print("enter the second number:");
        double num2 = scan.nextDouble();
        switch(ch){
            case 1:
                System.out.print("result:"+ num1 + num2);
                break;
            case 2:
                System.out.print("result:" + (num1-num2)); 
                break;
            case 3:
                System.out.print("result:"+ (num1*num2));
                break;       
            case 4:
                if(num2!=0){
                    System.out.print("result:"+ (num1/num2));
                }
                else{
                    System.out.print("division by zero is not allowed");


                }
                break;
            default:
                System.out.print("invalid choice");
        }
    
    }
}

    

