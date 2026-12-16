import java.util.ArrayList;

public class container_with_most_water2 {
    public static int storewater(ArrayList<Integer>height){
        int mw =0;
        int lp =0;
        int rp =height.size()-1;
        while(lp<rp){
        int ht = Math.min(height.get(lp), height.get(rp));
        int wt =rp-lp;
        int cw=ht*wt;
        mw=Math.max(mw,cw);
        //update pointer
        if(height.get(lp)< height.get(rp)){
            lp++;
        }
        else{
            rp--;
        }
        }
        return mw;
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
