public class pract1 {

    static int max(int[] arr, int n) {
int maxi=Integer.MIN_VALUE;
        if (n == 1) {
            return arr[0];
        }
        int submax=max(arr,n-1);
        if(submax>maxi){
            maxi=submax;
        }
        return Math.max(arr[n-1],maxi);
    }


        public static void main (String[]args){
        // according to me the code of returning maximum element of array

            int[] arr = {1, 2, 3, 454, 23, 12, 32, 33};
            int answer = max(arr, arr.length);
            System.out.println(answer);


        }
    }
