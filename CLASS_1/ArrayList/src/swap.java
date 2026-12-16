import java.util.ArrayList;
import java.util.*;
public class swap  {
    public static  void main (String [] args ){
        ArrayList<Integer> list=new ArrayList<>();
        list.add(11);
        list.add(12);
        list.add(13);
        list.add(14);
        // temp = list , list = list ,list = temp
        int indx =0, indx1= 3;
        int temp = list.get(indx);
        list.set(indx,list.get(indx1));
        list.set(indx1,temp );
        System.out.println(list);
    }
}
