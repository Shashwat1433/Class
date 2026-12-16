import java.util.*;
public class Pairsum_1 {
    public static boolean pairsum(ArrayList<Integer> list, int target){
        for(int i =0;i<list.size();i++){
            for(int j =0;j<list.size();j++){
                if(list.get(i)+list.get(j)==target){
                    return true;
                }
            }
        }
        return false;
    }
    public static void main (String []args){
        ArrayList<Integer>list = new ArrayList<>();
        list.add(10);
        list.add(11);
        list.add(12);
        list.add(13);
        list.add(14);
        list.add(15);
        int target =21;
        System.out.println(pairsum(list,target));
    }
}
