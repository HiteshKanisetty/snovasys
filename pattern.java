// package snovasys;

// 5 * 5 pattern
// public class pattern {
//     public static void main(String[] args) {
//         String s="12345";
//         for(int i=0;i<s.length();i++){
//             for(int j=0;j<s.length();j++){
//                 System.out.print(s.charAt(j)+" ");
//             }
//             System.out.println();
//         }
//     }
// }

//right angle triangle

// public class pattern{
//     public static void main(String[] args) {
//           String s="253";
//             for(int i=0;i<s.length();i++){
//                 for(int j=0;j<=i;j++){
//                     System.out.print(s.charAt(j)+" ");
//                 }
//                 System.out.println();
//             }

//             for(int i=0;i<s.length()-1;i++){
//                 for(int j=0;j<=i;j++){
//                     System.out.print(s.charAt(j+1)+" ");
//                 }
//                 System.out.println();
//             }

//             for(int i=0;i<s.length()-2;i++){
//                 for(int j=0;j<=i;j++){
//                     System.out.print(s.charAt(j+2)+" ");
//                 }
//                 System.out.println();
//             }
//     }
// }

//inverted right angle

// public class pattern{
//     public static void main(String[] args) {
//           String s="12345";
//         //   System.out.println(s.length());
//             for(int i=s.length();i>0;i--){
//                 for(int j=0;j<i;j++){
//                     System.out.print(s.charAt(j)+" ");
//                 }
//                 System.out.println();
//             }
//     }
// }


// for(int k=5;k>i;k--){
//                    System.out.print("*");
//                }
//print prime numbers in pattern by user only gives n number
// import java.util.Scanner;
// public class pattern{
//     public static void main(String[] args) {
//           Scanner sc=new Scanner(System.in);
//           System.out.println("Enter n value:");
//           int n=sc.nextInt();
//           int count=0;
//           String s="";
//           for(int i=2;count<n;i++){
//             boolean isPrime=true;
//             for(int j=2;j<=Math.sqrt(i);j++){
//                 if(i%j==0){
//                     isPrime=false;
//                     break;
//                 }
//             }
//             if(isPrime){
//                 s+=i;
//                 count++;
//             }
//           }

//           for(int i=0;i<s.length();i++){
//             for(int j=0;j<=i;j++){
//                 System.out.print(s.charAt(j)+" ");
//             }
//             System.out.println();
//           }
//     }
// }

// box

// public class pattern{
//     public static void main(String[] args) {
//           String s="12345";
//         //   System.out.println(s.length());
//             for(int i=0;i<5;i++){
//                 for(int j=0;j<5;j++){
//                     if(i==0 || i==4 || j==0 ||j==4){
//                         System.out.print(s.charAt(j));
//                     }else{
//                         System.out.print(" ");
//                     }
//                 }
//                 System.out.println();
//             }
//     }
// }


// X pattern
// class pattern{
//     public static void main(String[] args) {
//            for(int i=0;i<5;i++){
//                 for(int j=0;j<5;j++){
//                    if(i==j || i+j==4){
//                     System.out.print("* ");
//                    }else{
//                     System.out.print("  ");
//                    }
//                 }
//                 System.out.println();
//             }
//     }
// }

// Right shift pattern  rhombus,parallelogram

// class pattern{
//     public static void main(String[] args) {
//            for(int i=0;i<5;i++){
//                 for(int j=0;j<5;j++){
//                    System.out.print("*");
//                 }
//                 System.out.println();
//                 for(int k=0;k<=i;k++){
//                     System.out.print(" ");
//                 }
//             }
//     }
// }

//left shift pattern rhombus,parallelogram

// class pattern{
//     public static void main(String[] args) {
//            for(int i=0;i<5;i++){
//                for(int k=4;k>i;k--){
//                    System.out.print(" ");
//                }
//                 for(int j=0;j<5;j++){
//                    System.out.print("*");
//                 }
//                 System.out.println();
//             }
//     }
// }

// import java.util.Arrays;

// class pattern{
//     public static void main(String[] args) {
//        for(int i=0;i<=4;i++){
//         for(int j=0;j<i;j++){
//             System.out.print("* ");
//         }
//         System.out.println();
//        }
//        for(int i=3;i>=1;i--){
//         for(int j=0;j<i;j++){
//             System.out.print("* ");
//         }
//         System.out.println();
//        }
//     }
// }
// *        *
//          **
//print  ****** 
//          **
//          *

// class pattern{
//     public static void main(String[] args) {
//         int n=3;
//         int mid=n/2;


//         for(int i=0;i<n;i++){
//             for(int j=0;j<=i;j++){
//                 System.out.print("* ");
//             }
//             System.out.println();
//         }

//         for(int i=n-1;i>=1;i--){
//             for(int j=0;j<i;j++){
//                 System.out.print("* ");
//             }
//             System.out.println();
//         }
//     }
// }

// class pattern{
//     public static void main(String[] args) {
//         int n=5;
//         int m=6;
//         for(int i=0;i<n;i++){
//             for(int j=0;j<m;j++){
//                 if(i==n/2 || j==3){
//                     System.out.print("* ");
//                 }else{
//                     System.out.print("  ");
//                 }
//             }
//             System.out.println();
//         }
//     }
// }

// class pattern{
//     public static void main(String[] args) {
//         int n=5;
//         int m=6;
//         int midc=m/2+1;
//         for(int i=0;i<n;i++){
//             if(i<n/2 || i>n/2){
//                 for(int j=0;j<n;j++){
//                     if(j==m/2 || (i==1 && j==4)||(i==3 && j==4)){
//                         System.out.print("* ");
//                     }else{
//                         System.out.print("  ");
//                     }
//                 }
                
//             }
//             System.out.println();
//             for(int j=0;j<m;j++){
//                 if(i==(n/2)-1){
//                     System.out.print("* ");
//                 }
//             }
           
//         }
//     }
// }

// class pattern{
//     public static void main(String[] args) {
//         int n=5;
//          for(int i=1;i<=n;i++){
//              for(int j=n;j>=i;j--){
//                  System.out.print("*");
//                 }
//                 for(int k=1;k<2*i-1;k++){
//                     System.out.print(" ");
//                 }

//             for(int j=n;j>=i;j--){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//         for(int i=2;i<=n;i++){
//            for(int j=1;j<=i;j++){
//                 System.out.print("*");
//             }
//              for(int k=2*n-i;k>i;k--){
//                     System.out.print(" ");
//                 }
//             for(int j=1;j<=i;j++){
//                 System.out.print("*");
//             }
//             // System.out.println();
//             System.out.println();
//         }
//     }
// }

class pattern{
    public static void main(String[] args) {
        int n=5;
        for(int i=1;i<=n;i++){
            for(int k=n;k>i;k--){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            for(int j=i;j>1;j--){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=1;i<n;i++){
            for(int k=1;k<=i;k++){
                System.out.print(" ");
            }
            for(int j=n;j>i;j--){
                System.out.print("*");
            }
            for(int j=1;j<n-i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}