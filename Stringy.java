// public class Stringy {
//     public static void main(String[] args) {
//         String s="aabccda";
//         int iterations=0;//1
//         while(true){
//             boolean found=false;
//             for(int i=0;i<s.length()-1;i++){ //i=1
//                 if(s.charAt(i)==s.charAt(i+1)){
//                     s=s.substring(0,i)+s.substring(i+2);//if aabccda -> bccda i=0

//                     //if bccda -> bda i=1 if bda -> da i=0
//                     iterations++;
//                     found=true;
//                     break;
//                 }
//             }
//             if(!found){
//                 break;
//             }
//         }
//         System.out.println(iterations);
//     }
// }

// world wide web

// public class Stringy{
//     public static void main(String[] args) {
//         String[] s={"flower","flight","flow","flinstone"};
//         String prefix=s[0];
//         for(int i=0;i<s.length;i++){
//             while(s[i].indexOf(prefix)!=0){
//                 prefix=prefix.substring(0,prefix.length()-1);
//                 if(prefix.isEmpty()){
//                     System.out.println(" ");
//                 }
//             }
//         }
//         System.out.println(prefix);
//         // System.out.println(s[2].indexOf(prefix));//0,-1
//     }
// }

// import java.util.ArrayList;
// import java.util.List;

// class Stringy{
//     public static void answer(int n){
//         List<String> arr=new ArrayList<>();
//         for(int i=1;i<n;i++){
//             if(i%3==0 && i%5==0){
//                 arr.add("flixbuzz");
//             }else if(i%3==0){
//                 arr.add("flix");
//             }else if(i%5==0){
//                 arr.add("buzz");
//             }else{
//                 arr.add(Integer.toString(i));
//             }
//         }
//         System.out.println(arr);
//     }
//     public static void main(String[] args) {
//     int n=10;
//     answer(n);
//     }
// }


// class Stringy{
// public static void main(String[] args) {
//     int n=10;
//     answer(n);
// }
// }

// class Stringy{
//     public static void main(String[] args) {
//         String str="aabccda";
//         int iterations=0;
//        while(true){
//         boolean found=false;
//         for(int i=0;i<str.length()-1;i++){
//             if(str.charAt(i)==str.charAt(i+1)){
//                 str=str.substring(0,i)+str.substring(i+2);
//                 iterations++;
//                 found=true;
//                 break;
//             }
//         }
//         if(!found){
//             break;
//         }

//        }
//        System.out.println(iterations);
//     }
// }

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Stack;

// class Stringy{
//      public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);

//         String sentence =sc.nextLine();
//         String sub=sc.nextLine();
//         String[] words=sentence.split(" ");
//         StringBuilder builder=new StringBuilder();

//         for(String word:words){
//             if(!word.equals(sub)){
//                 builder.append(word).append(" ");
//             }
//         }

//         sentence=builder.toString().trim();
//         System.out.println(sentence);
//     }
// }

//a#b#c#

// class Stringy{
//     public static void main(String[] args) {
//         String str="#a#b#c#d";
//         StringBuilder hash=new StringBuilder();
//         StringBuilder normal=new StringBuilder();

//         for(char ch:str.toCharArray()){
//             if(ch=='#'){
//                 hash.append(ch);
//             }else{
//                 normal.append(ch);
//             }
//         }
//         System.out.println(hash.toString()+normal.toString());
//     }
// }

//aaabbbcccdd --> a3b3c3d2

// class Stringy{
//     public static void main(String[] args) {
//         String str="aaabbcccdd";
//         StringBuilder bld=new StringBuilder();
//         int count=1;
//         for(int i=1;i<str.length();i++){
//             if(str.charAt(i)==str.charAt(i-1)){
//                 count++;
//             }else{
//                 bld.append(str.charAt(i-1)).append(count);
//                 count=1;
//             }
//         }
//         bld.append(str.charAt(str.length()-1)).append(count);
//         System.out.println(bld.toString());
//     }
// }

class Stringy{
    public static void main(String[] args) {
        String str="{[(]]}";
        Map<Character,Character> seq=new HashMap<>();
        seq.put('}', '{');
        seq.put(')', '(');
        seq.put(']', '[');
        Stack<Character> st=new Stack<>();
        for(char c:str.toCharArray()){
            if(seq.containsKey(c)){
                char top=st.isEmpty()?'#':st.pop();
                if(top!=seq.get(c)){
                    System.out.println("Not matched");
                    break;
                }
            }else{
                st.push(c);
            }
        }
        System.out.println(st.isEmpty()?"Valid":"not valid");
    }
}