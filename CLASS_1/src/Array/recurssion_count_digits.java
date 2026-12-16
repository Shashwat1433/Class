package Array;
import java.util.Scanner;
public class recurssion_count_digits {
    public static int count(int a){
        if(a==0)return 0;
        return 1+count(a/10);
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.print(count(a));
    }
}
