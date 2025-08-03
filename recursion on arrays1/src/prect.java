public class prect {
    static void print1(int arr[], int n){

        if(n==0){
            System.out.println(arr[n]);
            return;

        }
        print1(arr, n-1);
        System.out.println(arr[n-1]);


        }

    public static void main(String[] args) {
        // print all elements from array using recursion
   int[]  arr1={1,2,3,4,5};
   print1(arr1,arr1.length);



    }

}

