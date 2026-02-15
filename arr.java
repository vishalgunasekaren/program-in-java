// import java.util.Scanner;
// public class arr {
//     public static void main(String[]arg){
//         Scanner scan = new Scanner(System.in);
//         System.out.print("enter the size:");
//         int size = scan.nextInt();
//         int[] mark = new int[size];
//         for (int i=0;i<size;i++){
//             System.out.print("enter the mark:");
//             mark[i] = scan.nextInt();
//         }
//         System.out.println("all maarks");
//         for(int marks:mark){
//             System.out.println(marks);
//         }
        
        
//         int sum =0;
//         for( int marks:mark){
//             sum+=marks;
            
//         }
//         System.out.println("total mark is:"+ sum);
        
//         double average = sum/(double)mark.length;
//         System.out.println("the average is:"+average);

//         int highiest=mark[0];
//         int lowest = mark[0];
//         for(int i=1;i<mark.length;i++){
//             if(mark[i]>highiest){
//                 highiest = mark[i]; 
                
//             }
//             if(mark[i]<lowest){
//                 lowest = mark[i];
//             }

//         }
//         System.out.println("the highiest is:"+highiest);
//         System.out.println("the lowest is:"+lowest);
        
        


        



//     }
    
// }


// 2d array


// import java.util.Scanner;
// class arr{
//     public static void main(String[]arg){
//         Scanner scan = new Scanner(System.in);

//         System.out.println("enter the row:");
//         int row = scan.nextInt();

//         System.out.println("enter the colm:");
//         int colm = scan.nextInt();

//         int[][] num = new int[row][colm];

//         System.out.println("enter the element:");
//         for(int i=0;i<row;i++){
//             for(int j=0;j<colm;j++){
//                 num[i][j]=scan.nextInt();
//             }
        
//         }
//         System.out.println("num is:");
//         for(int i=0;i<row;i++){
//             for(int j=0;j<colm;j++){
//                 System.out.print(num[i][j]+" ");
//             }
//             System.out.println();
//         }

//     }
// }
 
// import java.util.Scanner;
// class arr{
//     public static void main(String[]arg){    //main method starts
//         Scanner scan = new Scanner(System.in);  //creaater a scanner object

//         System.out.println("enter number of student:"); 
//         int stud = scan.nextInt(); //get a input from user

//         System.out.println("enter the number of subject");
//         int sub  = scan.nextInt();  //get a input from user 

//         int[][] arr = new int[stud][sub]; //create and declure an 2d ARRAY

        
//         for(int i=0;i<stud;i++){  // INPUT THE MARKS
//                 System.out.print("enter mark of student" +(i+1)+":");
//             for(int j=0;j<sub;j++){
//                 arr[i][j]=scan.nextInt();// INPUT LINE , STORE THE DATA

//             }
//         }
//         // dispaling the output
        
//         for(int i=0;i<stud;i++){
//             int total=0;                   //resets the total once loop sestarts again
//             System.out.print("student " +(i+1)+" mark:");
//             for(int j=0;j<sub;j++){
//                 System.out.print(arr[i][j]+" "); //prints the mark of the studs
//                 total+=arr[i][j];    //store the total value
                
//             }

            
//             double avg = (double)total/sub; //store the avg values 
//             System.out.println("|total="+total+"|average="+avg); 
            
           
//         }
        
        



//     }
//}


import java.util.Scanner;
class arr{
    public static void main(String[]arg){
        Scanner scan  = new Scanner(System.in);
         
    //size of the array
    System.out.print("enter the number of student:");
    int stud = scan.nextInt();

    System.out.print("enter the number of subject:");
    int sub = scan.nextInt();

    // create and declure the array
    int[][] arr = new int[stud][sub];
    

    //input the values
    for(int i=0;i<stud;i++){
        System.out.print("enter student"+(i+1)+"mark:");
        for(int j=0;j<sub;j++){
            arr[i][j] = scan.nextInt();
        }
    }
    for(int i=0;i<stud;i++){
        System.out.print("the student"+(i+1)+"mark:");
        for(int j=0;j<sub;j++){
            System.out.print(arr[i][j]+" "); 
        }
        System.out.println();

    }

    for(int j=0;j<sub;j++){
        int highiest = arr[0][j];
        for(int i=0;i<stud;i++){
            if(arr[i][j]>highiest){
                highiest=arr[i][j];
            }

        }
        System.out.println("the highiest of subject"+(j+1)+":"+highiest);

    }
   

    
    


    

    }




    }
