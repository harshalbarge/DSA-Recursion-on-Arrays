public class revise2 {


    static void subsetsum(int arr[],int idx,int sum){

        if(idx>= arr.length){
            System.out.println(sum);
            return;

        }
        subsetsum(arr,idx+1,sum+arr[idx]);
        subsetsum(arr,idx+1,sum);



    }

    public static void main(String[] args) {

        int [] arr={1,2,3};
        subsetsum(arr,0,0);
    }
}
