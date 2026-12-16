//package Array;
//import java.util.Scanner;
//public class recurssion_sum_of_n {
//    public static int sum(int a){
//        if(a==0)return 0;
//        return a+sum(a-1);
//    }
//    public static void main(String[]args){
//        Scanner sc = new Scanner(System.in);
//        int a = sc.nextInt();
//        System.out.print(sum(a));
//    }
//}

//sum of dig
package Array;
import java.util.Scanner;
public class recurssion_sum_of_n {
    public static int sum(int a){
        if(a==0)return 0;
        return a%10+sum(a/10);
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.print(sum(a));
    }
}
