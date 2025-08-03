public class pract2 {
    static int max(int arr[],int n){
        if(n== arr.length-1){
            return arr[n];
        }
        int small_max=max(arr,n+1);
        return Math.max(small_max,arr[n]);

    }


    public static void main(String[] args) {
        // video anusar we are doing return maximum element of array
int[] arr={1,23,42,13,12,121};

int answer=max(arr,0);
        System.out.println(answer);

    }
}
