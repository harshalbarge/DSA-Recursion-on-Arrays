public class pract4 {

    static  int sumarray(int arr[],int n){
        if(n==arr.length-1){
            return arr[n];
        }
        return arr[n]+sumarray(arr,n+1);
    }

    public static void main(String[] args) {
        //  yt video anusar apn sum return karaychay array ch
        int [] arr={1,2,3,4};
        int sum=sumarray(arr,0);
        System.out.println(sum);


    }
}
