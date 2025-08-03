public class pract {


    static  int height(int arr[],int idx ,int n){

        // base case
        if(idx== n-1){
            return 0;
        }
        int a= Math.abs( arr[idx]-arr[idx+1])+height(arr,idx+1,n);
        if(idx==n-2){
            return a;
        }


        int b=Math.abs(arr[idx]-arr[idx+2])+height(arr,idx+2,n);
        if(a<b){
            return a;
        }
        else{
            return b;
        }


    }


    public static void main(String[] args) {

        int arr[]={10,30,40,20};
        int ans=height(arr,0,3);
        System.out.println(ans);



    }
}
