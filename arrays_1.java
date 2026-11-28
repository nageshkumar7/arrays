public class arrays_1 {
    // initialization of array

    public static void main(String[] args) {
        int[] a = {10, 20, 30};

        for (int i = 0; i < a.length; i++) {
            System.out.println(a[i]);
        }

        for (int i : a) {
            System.out.print(i + ",");
        }
    }
}
//QUESTION 1

// public class Arrays {
//     public static void main(String[] args) 
//     {
//         int [] a={10,20,30};
//         for(int i=0;i<a.length;i++)
//         {
//             System.out.println(a[i]);
//         }
//         for(int i:a)
//         System.out.print(i+",");
//     }
// }

//QUESTION 2

// import java.util.Scanner;
// public class Arrays {

//     public static void main(String[] args)
//     {
//       Scanner sc=new Scanner(System.in);
//       int[] arr=new int [5];
//       for(int i=0; i<arr.length;i++) {
//         System.out.println("Enter a number:"+i+ ":");
//         arr[i]=sc.nextInt();
//       }  
//       System.out.println("Array elements");
//       for(int i=0;i<arr.length;i++){
//         System.out.println(arr[i]);
//       }
//       sc.close();
//     }
// }/

//QUESTION 3

// public class Arrays {

//   public static void main(String[]args){
//     int arr[]={2,3,10,20};
//     int ans=1;
//     int n=arr.length;
    
//     for(int i=0;i<=arr.length;i++){
//       int value =arr[i];
//       ans=ans*value;
//     }
//     System.out.println(ans);
//   }
// }

//QUESTION 4

//CHAEK MINIMUM VALUE 

// public class Arrays {

//   public static void main(String[]args){
//     int arr[]={2,3,-5,21,10};
//     int n = arr.length;
//     int minValue=arr[0];
//     for(int i=0;i<=n-1;i++){
//       if (arr[i]<minValue) {
//         minValue=arr[i];
//       }
//     }
//     System.out.println(minValue);
//   }
// }

//QUESTION 5

//CHEACK MAXIMUM VALUE

// public class Arrays {

//   public static void main(String[] args) {
//     int arr[]={2,4,8,10,20,67};
//     int n=arr.length;
//     int max=arr[0];
//     for(int i=0;i<=n-1;i++){
//       if (arr[i]>max) {
//         max=arr[i];
        
//       }
//     }
//     System.out.println(max);
//   }
// }

// 

//QUESTION 6

//ARRAYS SUMS

// public class Arrays {

//   public static void main(String[] args) {
//     int arr[]={10,20,30,40,50};
//     int sum =0;
//     for(int i=0;i<arr.length;i++){
//       sum=sum+arr[i];
//     }
//     System.out.println("Sum="+sum);
//   }
// }

// QUESTION 7 AVERAGE OF ARRAY

// public class Arrays {

//   public static void main(String[] args) {
//     int arr []={10,20,30,40,50};
//     int sum=0;
//     for(int i=0;i<arr.length;i++){
//       sum=sum+arr[i];
//     }
//     int average=(int)sum/arr.length;
//     System.out.println("Average="+average);
//   }
// }

//QUESTION 8 Maximum Element

// public class Arrays {

//   public static void main(String[] args) {
//     int arr[]={10,20,30,40,50};
//     int max=arr[0];
//     for(int i=0;i<arr.length;i++){
//       if (arr[i]>max) {
//         max=arr[i];
//       }
//     }
//     System.out.println("Maximum="+max);
//   }
// }

//QUESTION 9 Minimum Element

// public class Arrays {

//   public static void main(String[] args) {
//     int arr[]={10,20,30,40,50};
//     int minValue=arr[0];
//     for(int i=0;i<arr.length;i++){
//       if (arr[i]<minValue) {
//         minValue=arr[i];
//       }
//     }
//     System.out.println("Maximum="+minValue);
//   }
// }

//QUESTION 10 Even and Odd Elements

// public class Arrays {

//   public static void main(String[] args) {
//     int arr []={10,15,20,25,30,35};
//     for(int i=0;i<arr.length;i++){
//       if (arr[i]%2==0) {
//         System.out.println(arr [i] + " is even");
//       }
//       else{
//         System.out.println(arr[i] + " is odd");
//       }
//     }
//   }
// }/

//QUESTION 11 Search an Element

// public class Arrays {

//   public static void main(String[] args) {
//     int arr[]={10,20,30,40,50};
//     int target=10;
//     boolean found=false;
//     for(int i=0;i<arr.length;i++)
//       {
//       if (arr[i]==target) 
//         {
//         found =true;
//         break;
//         }
//       }

//     if (found) 
//       {
//       System.out.println("Element found");
//      }

//     else
//       {
//         System.out.println("Element not found");
//       }
//   }
// }

//QUESTION 12 Search + Index

// public class Arrays {

//   public static void main(String[] args) {
//     int arr []={10,20,30,40,50};
//     int target=50;
//     for(int i=0;i<arr.length;i++){
//       if (arr[i]==target) {
//         System.out.println("found at index="+i);
//       }
//     }
//   }
// }

//QUESTION 13 REVERSE ARRAY
// import java.util.*;
// public class Arrays {

//   public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);
//     System.out.println("Enter a number:");
//     int arr []={10,20,30,40,50};
    
//     for(int i =arr.length-1;i>=0;i--){
//       System.out.print(arr[i]+ " ");
//     }
//   }
// }

// public class Arrays {

//   public static void main(String[] args) {
//      int arr[]=new int[3];
//      arr[0]=10;
//      arr[1]=20;
//      arr[2]=30;
//     for(int b :arr){
//       System.out.println(b+" ");
//     }
//   }
// }

// import java.util.*;
// public class Arrays {

//   public static void main(String[] args) {
//     int arr[]=new int [3];
//     Scanner sc= new Scanner(System.in);
//     System.out.println("Enter elements in array:");
//     for(int i=0;i<arr.length;i++)
//     {
//       arr [i]=sc.nextInt();
//     }
//     System.out.println("Enter array elements:");
//     for(int i=0;i<arr.length;i++)
//       {
//         System.out.println(arr[i]+"  ");
//       }
//       System.out.println("\nArray Length : "+ arr.length);
//   }
// }

// import java.util.*;
// public class Arrays {
// public static void main(String[] args) {
//     int arr[]=new int[5];
//     Scanner sc=new Scanner(System.in);
//     System.out.print("Enter a elements: ");
//     for(int i=0;i<arr.length;i++){
//       arr[i]=sc.nextInt();
//     }
//     System.out.print("Array elements: ");
//     for(int i=arr.length-1;i>=0;i--){
//       System.out.print(arr[i]+ " ");
//     }
//   }
// }

//copy all elements of one array to another 
// import java.util.*;
// public class Arrays {

//   public static void main(String[] args) {
//     int arr[]=new int [5];
//     int brr[]=new int [5];
//     Scanner sc=new Scanner(System.in);
//     System.out.println("Enter value in first array elements:");
//     for(int i=0;i<arr.length;i++)
//     { 
//       arr[i]=sc.nextInt();

//     }
//     System.out.println("First array elements :");
//     for(int i=0;i<arr.length;i++)
//     {
//       System.out.println(arr[i]+" ");
      
//     }
//     System.out.println("Second array elements:");
//     for(int i=0;i<arr.length;i++)
//     {
//       brr[i]=arr[i];
//       System.out.println(brr[i]+" ");

//     }
//   }
// }


// import java.util.*;
// public class Arrays {

//   public static void main(String[] args) {
//     int arr[]=new int [5];
//     int sum=0;
//     Scanner sc = new Scanner(System.in);
//     System.out.println("Enter the value:");
//     for(int i=0;i<arr.length;i++){
//       arr[i]=sc.nextInt();

//     }
//     System.out.print("Array element: ");
//     for(int i=0;i<arr.length;i++){
//       System.out.println(arr[i]+" ");
//       sum=sum+arr[i];
//     }
//     System.out.println("Addition="+sum);
//   }
// }

//search an element in array

// import java.util.Scanner;
// public class Arrays {

//   public static void main(String[] args) {
//     int arr[]=new int [5];
//     int n;
//     int count =0;
//     Scanner sc= new Scanner(System.in);
//     System.out.print("Enter array element:");
//     for(int i=0;i<arr.length;i++){
//       arr[i]=sc.nextInt();
//     }
//     System.out.print("Enter Array element:");

//     for(int i=0;i<arr.length;i++){
//       System.out.print(arr[i]+" ");
//     }
//     System.out.print("Enter search element: ");
//     n=sc.nextInt();

//     for(int i=0;i<arr.length;i++){
//       if (arr[i]==n) {
//         count++;
        
//       }
//     }
//     if (count>0) {
//       System.out.print("Item found:");
      
//     }
//     else{
//       System.out.println("Item not found:");
//     }
//   }
// }

//FIND AVG OF ARRAY ELEMENTS

// import java.util.*;
// public class Arrays {

//   public static void main(String[] args) {
//     int sum=0;
//     double avg;
//     int arr[]=new int[5];
//     Scanner sc=new Scanner(System.in);
//     System.out.println("Enter array elements:");
//     for(int i=0;i<arr.length;i++){
//       arr[i]=sc.nextInt();
//     }

//     System.out.println("Array elements:");
//     for(int i=0;i<arr.length;i++){
//       System.out.println(arr[i]+" ");
//     }
//     for(int i=0;i<arr.length;i++){
//       sum=arr[i]+sum;
//     }
//     avg=sum/5;
    
    
//     System.out.println("\n Addition= "+sum+" "+"\n Average="+avg);
    
//   }
// }

//Arrange array elements in ascending order

// import java.util.*;
// public class Arrays {

//   public static void main(String[] args) {
//     int arr[]=new int[5];
//     int temp=0;
//     Scanner sc=new Scanner(System.in);
//     System.out.print("Enter array elements:");
//     for(int i =0;i<arr.length;i++){
//       arr[i]=sc.nextInt();
//     }
//     System.out.print("Array elements:");
//     for(int i=0;i<arr.length;i++){
//       for(int j=i+1;j<arr.length;j++){
//         if (arr[i]>arr[j]) {
//           temp=arr[i];
//           arr[i]=arr[j];
//           arr[j]=temp;
          
//         }
//       }
//     }
//     for(int i=0;i<arr.length;i++){
//        System.out.print("\n Order="+arr[i]+" ");
//     }
//   }
// }

//Arrange array elements in descending order

// import java.util.*;
// public class Arrays {

//   public static void main(String[] args) {
//     int arr[]=new int[5];
//     int temp;
//     Scanner sc=new Scanner(System.in);
//     System.out.print("Enter the value of array element:");
//     for(int i=0;i<arr.length;i++){
//       arr[i]=sc.nextInt();
//     }
//     for(int i=0;i<arr.length;i++){
//       for(int j=i+1;j<arr.length;j++){
//         if (arr[i]<arr[j]) {
//           temp=arr[i];
//           arr[i]=arr[j];
//           arr[j]=temp;
//         }
//       }
//     }
//     for(int i=0;i<arr.length;i++){
//       System.out.print("\nDescending order="+arr[i]+" ");
//     }
//   }
// }

// import java.util.Scanner;
// import java.util.Arrays;
// public class Arrays {

//   public static void main(String[] args) {
//     int arr[]=new int[5];
//     Scanner sc=new Scanner(System.in);
//     for(int i=0;i<arr.length;i++){
//       arr[i]=sc.nextInt();
//     }
//     Arrays.sort(arr);
//     for(int i=0;i<arr.length;i++){
//       System.out.println(arr[i]+" ");
//     }
//   }
//}

//ARRAYS COMPARASION
//1. ==
//2. equals()
// public class Arrays {

//   public static void main(String[] args) {
//     int arr[]={10,20,30,40,50,};
//     int brr[]={10,20,30,40,50,};
//     if (arr==brr) {
//       System.out.println("Both are equal");
      
//     }
//     else{
//       System.out.println("Both are not equal");
//     }
     
//   }
// }
// import java.util.Arrays;
// public class Arrays {

//   public static void main(String[] args) {
//     int arr[]={10,20,30,40,50,};
//     int brr[]={10,20,30,40,50,};
//     if (Arrays.equals(arr,brr)) {
//       System.out.println("Both are equal");
      
//     }
//     else{
//       System.out.println("Both are not equal");
//     }
//   }
// }

//Find biggest element in array

// import java.util.Scanner;

// public class Arrays {

//   public static void main(String[] args) {
//     int arr[] = new int [5];
//     int max;
//     Scanner sc=new Scanner(System.in);
//     System.out.println("Enter array elements:");
//     for(int i=0;i<arr.length;i++){
//       arr[i]=sc.nextInt();

//     }
//     max=arr[0];
//     for(int i=1;i<arr.length;i++){
//       if (arr[i]>max) {
//         max=arr[i];
//       }
//     }
//     System.out.println("Maximum Elements="+max);
//   }
// }

//Find smallest element in array

// import java.util.Scanner;

// public class Arrays {

//   public static void main(String[] args) {
//     int arr[] = new int [5];
//     int min;
//     Scanner sc=new Scanner(System.in);
//     System.out.println("Enter array elements:");
//     for(int i=0;i<arr.length;i++){
//       arr[i]=sc.nextInt();

//     }
//     min=arr[0];
//     for(int i=1;i<arr.length;i++){
//       if (arr[i]<min) {
//         min=arr[i];
//       }
//     }
//     System.out.println("Minimum Elements="+min);
//   }
// }

//Insert element in an array 

// import java.util.Scanner;

// public class Arrays {

//   public static void main(String[] args) {
//     int size,loc,item,i;
//     Scanner sc=new Scanner(System.in);
//     System.out.print("\nEnter Array Size:");
//     size=sc.nextInt();
//     int arr[]=new int[size];
//     System.out.print("Enter array elements: ");
//     for(i=0;i<arr.length;i++){
//       arr[i]=sc.nextInt();


//     }

//     System.out.print("Enter array location:");
//     loc=sc.nextInt();
//     System.out.print("Enter new items:");
//     item=sc.nextInt();

//     for(i=size;i>loc;i--)
//     {
//       arr[i]=arr[i-1];
//     }
//     arr[loc]=item;
//     size++;
//     for(i=0;i<arr.length;i++){
//       System.out.print(arr[i]+" ");
//     }
//   }
// }

//Delete array element

// import java.util.*;
// public class Arrays {

//   public static void main(String[] args) {
//     int size,loc,i;
//     Scanner sc=new Scanner(System.in);
//     System.out.print("Enter arrat size=");
//     size=sc.nextInt();
//     int arr[]=new int [size];
//     System.out.print("Enter arrays elements=");
//     for(i=0;i<size;i++){
//       arr[i]=sc.nextInt();
//     }

//     System.out.print("Enter arrays locations=");
//     loc=sc.nextInt();
//     for(i=loc;i<size-1;i++){
//       arr[i]=arr[i+1];
//     }

//     size--;
//     for( i=0;i<arr.length;i++){
//       System.out.print(arr[i]+" ");

//     }
//   }
// }

//2-D ARRAY STYARTS

// public class Arrays {

//   public static void main(String[] args) {
//     int arr [][]={
//       {10,20,30},
//       {40,50,60},
//       {70,80,90},
//     };

//     for(int i=0;i<arr.length;i++){
//       for(int j=0;j<arr[i].length;j++){
//         System.out.print(arr[i][j]+" ");
//       }

//       System.out.println();
//     }
//   }
// }

//user input 2-d array prints

// import java.util.*;
// public class Arrays {

//   public static void main(String[] args) {
//     Scanner sc=new Scanner(System.in);
//     int arr [][]=new int [3][3];
//     System.out.println("Enter 9 elements: ");
//     for(int i=0;i<arr.length;i++){
//       for(int j=0;j<arr[i].length;j++){
//         arr[i][j]=sc.nextInt();
//       }
//     }

//     System.out.println("Matrix=");
//     for(int i=0;i<arr.length;i++){
//       for(int j=0;j<arr[i].length;j++){
//         System.out.print(arr[i][j]+" ");
//       }
//       System.out.println();
//     }
//   }
//}

//SUM OF ALL ELEMENTS

// public class Arrays {

//   public static void main(String[] args) {
//     int [][]arr={
//       {10,20,30},
//       {40,50,60},
//       {70,80,90},
//     };
//     int sum = 0;
//     for(int i=0;i<arr.length;i++){
//       for(int j=0;j<arr[i].length;j++){
//         sum=sum+arr[i][j];
//       }
//     }
//     System.out.println("Sum="+sum);
//   }
// }

//SUM OF ROW

// public class Arrays {

//   public static void main(String[] args) {
//     int arr [][]={
//       {10,20,30,},
//       {40,50,60},
//       {70,80,90},
//     };


//     for(int i=0;i<arr.length;i++){
//       int sum=0;
//       for(int j=0;j<arr[i].length;j++){
//         sum = sum+arr[i][j];
//       }
//       System.out.println("Row " +i+ " sum = " +sum);
//     }
//   }
// }

//SUM OF COLUMN

// public class Arrays {

//   public static void main(String[] args) {
//     int arr [][]={
//       {10,20,30,},
//       {40,50,60},
//       {70,80,90},
//     };


//     for(int j=0;j<arr[0].length;j++){
//       int sum=0;
//       for(int i=0;i<arr.length;i++){
//         sum = sum+arr[i][j];
//       }
//       System.out.println("Column " +j+ " sum = " +sum);
//     }
//   }
// }

// import java.util.*;
// public class Arrays {

//   public static void main(String[] args) {
    
  
    
//     Scanner sc=new Scanner(System.in);

//     // Rows and columns input
//     System.out.println("Enter number of row:");
//     int rows=sc.nextInt();
//     System.out.println("Enter number of column:");
//     int cols=sc.nextInt();

//     // 2D array create
//     int arr[][]=new int[rows][cols];

//     // Array elements input
//     System.out.println("Enter array elements:");
//     for(int i=0;i<arr.length;i++){
//       for (int j=0;j<arr.length;j++){
//         System.out.println("arr["+i+"]["+j+"]=");
//         arr[i][j]=sc.nextInt();
//       }
//     }

//     //calculate rows wise sum
//     for(int i=0;i<arr.length;i++){
//       int sum=0;
//       for(int j=0;j<arr[i].length;j++){
//         sum=sum+arr[i][j];
//       }
//       System.out.println(" Rows " +i+ " sum = "+sum);
//     }
//   }
// }



