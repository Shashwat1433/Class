import java.util.ArrayList;

public class container_with_most_water {
    public static int storewater(ArrayList<Integer>height){
        int maxw =0;
        for(int i =0;i< height.size();i++){
            for(int j =i+1;j< height.size();j++){
               int ht = Math.min(height.get(i), height.get(j) );
               int width =j-i;
               int currentw = ht * width;
               maxw=Math.max(maxw,currentw);
            }
        }
        return maxw;
    }
    public static void main (String [] args){
        ArrayList<Integer> height  = new ArrayList<>();
        height.add(122);
        height.add(11);
        height.add(12);
        height.add(15);
        height.add(13);
        height.add(16);
        height.add(188);
        height.add(19);
        System.out.println(storewater(height));
    }
}
