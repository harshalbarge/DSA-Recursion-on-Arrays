import java.util.ArrayList;

public class pract4 {


    static ArrayList<Integer> allindex(int arr[],int idx,int target) {

        if (idx >= arr.length) {
            return new ArrayList<Integer>();

        }
        ArrayList<Integer> ans = new ArrayList<>();
        if (arr[idx] == target) {
            ans.add(idx);
        }
         ArrayList < Integer > smallans = allindex(arr, idx + 1, target);
        ans.addAll(smallans);
        return ans;

    }

    public static void main(String[] args) {


        int arr[]={1,2,3,1,11,21,21,22,12,12,11,20};
        ArrayList<Integer> ans=allindex(arr,0,11);
        System.out.println(ans);


        // return the arraylist instead of printing the numbers




    }
}
