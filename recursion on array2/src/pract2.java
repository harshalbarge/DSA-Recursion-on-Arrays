public class pract2 {
    static void find(int arr[],int idx,int n){
        if(idx>= arr.length){
            System.out.print("");
            return;

        }
        if(arr[idx]==n){
            System.out.println(idx);

        }
        find(arr,idx+1,n);
    }


    public static void main(String[] args) {
 // hita mi majya ulta padhatina kelay apan sagle index print kelay jita ha number occur hoil
        int arr[]={12,21,23,32,12,113,15,2,13};

        find(arr,0,12);
    }
}
