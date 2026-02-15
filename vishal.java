import java.util.Scanner;
public class vishal {

    public static void main(String[]arg){
        Scanner scan = new Scanner(System.in);
        System.out.print("enter the sub1 mark:");
        int sub1 = scan.nextInt();
        System.out.print("enter the sub2 mark:");
        int sub2 = scan.nextInt();
        System.out.print("enter the sub3 mark");
        int sub3 = scan.nextInt();
        int sum = sub1+sub2+sub3;
        double avr = sum/3;
        System.out.print(avr);
        if (avr>=90){
            System.out.print("grade A");
        }
        else if(avr>=70&&avr<90){
            System.out.print("grade B");

        }
        else if(avr>=60&&avr<70){
            System.out.print("grade c");
        }
        else if(avr>=40&&avr<60){
            System.out.print("grade d");
        }
        else{
            System.out.print("fail");
        }

    }
}   

