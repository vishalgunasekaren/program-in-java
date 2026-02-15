// public class sample {
//     public static void main(String[] arg){

//         int i = 1;
//         while(i<4){
//             System.out.println("hi");
//             int j = 1;

//             while(j<=3){
//                 System.out.println("hello");
//                 j++;

//             }


//             i++;
//         }

//     }
    
// }



// class sample{
//     public static void main(String[]arg){
//         int i=10;
//         while(i>=1){
//             System.out.println("hi"+i);

//             int j=4;
//             while(j<=3){
//                 System.out.println("hello");
//                 j++;
//             }
//             i--;
//         }
//     }
// }



// import java.util.Scanner;
// class sample{
//     public static void main(String[]arg){
//         Scanner scan = new Scanner(System.in);
//         System.out.print("enter the size :");
//         int n = scan.nextInt();

//         int[] num = new int[n];
//         for(int i=0;i<4;i++){
//             System.out.print("enter number:");
//             num[i] = scan.nextInt();
//         }
//         System.out.println("numbers are");
//         for(int i=0;i<num.length;i++){
//             System.out.println(num[i]);
//         }
        
//     }
// }
 
// import java.util.Scanner;
// class sample{
//     public static void main(String[]arg){
//         Scanner scan = new Scanner(System.in);
//         System.out.println("enter the size:");
//         int n = scan.nextInt();
//         int[] num = new int[n];
//         for(int i=0;i<n;i++){
//             System.out.print("enter the number:");
//             num[i] = scan.nextInt();
//         }
//         System.out.print("the numbers are:");
        

//         for(int i=0;i<n;i++){
//             System.out.println(num[i]);

//         }
    
//     }
// }
// import java.util.Scanner;
// class sample{
//     public static void main(String[]arg){
//         Scanner scan = new Scanner(System.in);
//         System.out.println("enter the size:");
//         int s = scan.nextInt();
//         int[] num = new int[s];
//         for(int  i=0;i<s;i++){
//             System.out.println("enter the number:");
//             num[i] = scan.nextInt();
//         }
//         System.out.println("the numbers are:");
//         for(int number:num){
//             System.out.println(number);
//         }


//         int sum = 0;
//         System.out.println("the sum of the element:");

//         for(int number:num){
//             sum+=number;
//         }
//         System.out.print(sum);
//     }
// }
// import java.util.Scanner;
// class sample{
    
//     static String getmeapen(int a, Scanner scan){
        
//         if(a>=10)
//              return "pen";
//         else
        
//             return "nothing";     
//         }
       


//     }

// class demo{
//     public static void main(String[]arg){
//         Scanner scan =new Scanner(System.in);
//         System.out.print("enter the value");
//         int a = scan.nextInt();
        
        
//         String str = sample.getmeapen(a,scan);
//         System.out.print(str);
        
//     }
    
// }


import java.util.Scanner;
class sample{
    public static void main(String[]arg){
        Scanner scan = new Scanner(System.in);

        System.out.println("enter the first string: ");
        String str1 = scan.nextLine();

        System.out.println("entr the second string: ");
        String str2 = scan.nextLine();

        System.out.println("Enter the index to find character: ");
        int index = scan.nextInt();

        if(index>=00&&index<str1.length()){
            char ch = str1.charAt(index);
            System.out.println("character at index "+index+ " is :"+ch);
            }
        else{
            System.out.println("invalid index ");
        }   
        String upper = str1.toUpperCase();
        System.out.print("the uppercase is :"+upper);

        String lower = str1.toLowerCase();
        System.out.println("the lowercase is :"+lower);

        int result = str1.compareTo(str2);
        if (result==0){
            System.out.print("both are equal");

        }
        else if(result>0){
        System.out.print("first is greater the sec");

    }
    else{
        System.out.print("first is smaller then second");
    }
}
}