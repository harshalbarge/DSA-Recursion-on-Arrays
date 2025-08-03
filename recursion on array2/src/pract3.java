public class pract3 {

    static void  find(int arr[],int idx,int n,int target){
        if(idx >= n){
            return;
        }
        if(arr[idx]==target){
            System.out.println(idx);

        }
        find(arr,idx+1,n,target);


    }


    public static void main(String[] args) {

        // video chya padhatine return every index where the  umber occures in array



        int arr[]={1,23,21,23,22,12,12,12,12,44,22,12,32};
        int n= arr.length;

        find(arr,0,n,12);






    }

}
