public class pract3 {

    static int sum(int[] arr,int n){
        int add=0;
        if(n==1){
            return arr[0];

        }
        int sub=sum(arr,n-1);
        return sub+arr[n-1];
    }

    public static void main(String[] args) {
        // return the sum of all elements in the array
        int arr[]={1,2,3};
        int answer=sum(arr,arr.length);
        System.out.println(answer);
    }
}
