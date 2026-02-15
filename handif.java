import java.util.Scanner;
// public class handif {
//     public static void main(String[] arg){
//         Scanner scan = new Scanner(System.in);
//         System.out.print("enter the sub1 mark:");
//         int sub1 = scan.nextInt();
//         System.out.print("enter the sub2 mark:");
//         int sub2 = scan.nextInt();
//         System.out.print("enter the sub3 mark:");
//         int sub3 = scan.nextInt();
//         int total = sub1+sub2+sub3;
//         double avr = total/3;
//         String result = (avr>=90)?"grade A"
                       
                       

//     }
    
// }

class handif{
    public static void main(String[] arg){
        Scanner scan = new Scanner(System.in);
        System.out.println("enter the st name:");
        String name = scan.next();
        System.out.println("enter the mark1:");
        int mark1 = scan.nextInt();
        System.out.println("enter the mark2:");
        int mark2 = scan.nextInt();
        System.out.println("enter the mark3:");
        int mark3 = scan.nextInt();
        if(mark1>=40){
            if(mark2>=40){
                if(mark3>=40){
                    int total = mark1+mark2+mark3;
                    double per = total/3.0;
                    System.out.println("\nStudent Name: " + name);
                    System.out.println("Percentage: " + per);

                    if(per>=75){
                        System.out.print("dis");
                    }
                    else if(per>=65&&per<75){
                        System.out.print("FC");
                    }
                    else if(per>=55&&per<65){
                        System.out.print("sc");
                    }
                    else if(per>=45&&per<55){
                        System.out.print("tc");
                    }
                    else{
                        System.out.print("pass");
                    }

                }
                else{
                    System.out.print("fail in sub3");
                }
            }
            else{
                System.out.print("fail in sub2");
            }

        }
        else{
            System.out.print("fail in sub1");
        }
    }
}