
// class calculator{          //it is a class which used to create an method 

//     int add(int n1,int n2){  //method 
//         int r = n1+n2;
//          return r;  //which return the value when its called  //which send a result back
//     }
// }

// public class methos {
//     public static void main(String[]arg){
//         int num1 = 4;
//         int num2 = 5;

//         calculator cal = new calculator(); // object used to call the 
//         int result = cal.add(num1,num2);  //calls the method 

//         System.out.println(result);
//     }
    
// }

// import java.util.Scanner;

// class addition{
//     int add(int a,int b){
//         int r = a+b;
//         return r;

//     }
// }

// class methos{
//     public static void main(String[]arg){
//         Scanner scan = new Scanner(System.in);
//         System.out.println("enter the number1:");
//         int num1 = scan.nextInt();
//         System.out.println("enter the number2:");
//         int num2 = scan.nextInt();

//         addition obj = new addition();
//          int result =  obj.add(num1, num2);
//          System.out.print("the result is:"+result);


//     }
// }



// import java .util.Scanner;

// class methos{
//     static void inputmarks(int[][] arr,Scanner scan){
//         for(int i=0;i<arr.length;i++){
//             System.out.println("enter the mark for student"+(i+1));
//             for(int j=0;j<arr[i].length;j++){
//                 System.out.print("subject"+(j+1)+":");
//                 arr[i][j] = scan.nextInt();
//             }
//         }
//     }


//     static void totalmark(int[][] arr){
//         for(int i=0;i<arr.length;i++){
//             int total = 0;
//             for(int j=0;j<arr[i].length;j++){
//                 total+=arr[i][j];
//             }
//             System.out.println("the total mark of student"+(i+1)+"is:"+total);
//         }

//     }
//     static void highest(int[][] arr){
//         int highest = arr[0][0];

//         for(int i=0;i<arr.length;i++){
//             for(int j=0;j<arr[i].length;j++){
//                 if(arr[i][j]>highest){
//                     highest = arr[i][j];
//                 }
//             }
//         }
//         System.out.println("the highiest mark is:"+highest);
//     }




    
//     public static void main(String[]arg){
//         Scanner scan = new Scanner(System.in);

//         System.out.print("enter the number of student:");
//         int stud  = scan.nextInt();
//         System.out.print("enter the number of subject:");
//         int subj = scan.nextInt();
        

//         int[][] arr = new int[stud][subj];
        


//         int choice;

//         do{
//             System.out.println("\nmenu");
//             System.out.println("1. enter marks");
//             System.out.println("2. show total marks");
//             System.out.println("3. show highiest mark");
//             System.out.println("4. exit");


//             System.out.print("enter your choice:");
//             choice = scan.nextInt();

//             switch(choice){
//                 case 1:
//                     inputmarks(arr, scan);
//                     break;
//                 case 2:
//                     totalmark(arr);
//                     break;
//                 case 3:
//                     highest(arr);
//                     break;
//                 case 4:
//                     System.out.println("exiting..");
//                     break;  
                
//                 default:
//                     System.out.println("invalid input");    



//             }
//         }
//         while(choice!=4);


//     }
    
// }



// NUMBER ANALYZER 

import java.util.Scanner;

class methods{

    static void numberanalyzer(int[] num, Scanner scan){
        System.out.println("enter the numbers");
        for(int i=0;i<num.length;i++){
            System.out.print("the number "+(i+1)+" is: ");
            
            num[i] = scan.nextInt();
            int result = num[i];  

        }
    }

    static void sumthenumber(int[] num){
        int total=0;
        for(int i = 0; i<num.length;i++){
            total+=num[i];
           
        }
        System.out.println("the sum of total is : "+total);
        System.out.println("the average is: "+ ((double)total/num.length));
    }

    static void findhighest(int[] num){
        int highest = num[0];
        for(int i = 0;i<num.length;i++){
            if(num[i]>highest){
                highest=num[i];
            }

        }
        System.out.println("the highest number is: " +highest);
    }

    static void findlowest(int[] num){
        int lowest = num[0];
        for(int i = 1;i<num.length;i++){
            if(num[i]<lowest){
                lowest=num[i];
            }
        }
        System.out.println("the lowest number is: " +lowest);
    }

    static void oddeven(int[] num){
        int evencount=0;
        int oddcount=0;
        for(int i=0;i<num.length;i++){
            if(num[i]%2==0){
                evencount++;    
            }
            else{
                oddcount++;
            }
        }
        System.out.println("evenvnumber = "+evencount);
        System.out.println("oddnumber = "+oddcount);
    }




    public static void main(String[]arg){
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter the size of an array :");
        int size = scan.nextInt();

        int[] num = new int[size];

        numberanalyzer( num,scan);
        sumthenumber(num);
        findhighest(num);
        findlowest(num);
    } 
}