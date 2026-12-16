import java.util.ArrayList;
import java.util.*;
public class max {
    public static  void main (String [] args ){
        ArrayList<Integer> list=new ArrayList<>();
        list.add(11);
        list.add(12);
        list.add(13);
        list.add(14);
        // reverse
        int max = Integer.MIN_VALUE;
        for(int i =0;i<= list.size();i++) {
            if (max <list.get(i)) {
                max = list.get(i);
            }
        }
            System.out.println(max+ " ");

//        System.out.println();
    }
}
