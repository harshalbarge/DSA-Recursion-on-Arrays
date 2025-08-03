public class subsetsum {

    static void subsetsum(int[] arr,int sum,int idx){
        if(idx>= arr.length){
            System.out.println(sum);
        return;
        }


        // two choices ektar current index add in curr answer
        int curr=arr[idx];
        subsetsum(arr,curr+sum,idx+1);


        // second choice current index direct print without adding
        subsetsum(arr,sum,idx+1);


    }


    public static void main(String[] args) {



        int arr[]={1,2};
        subsetsum(arr,0,0);

    }
}
