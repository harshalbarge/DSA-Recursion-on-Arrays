



public class pract1 {


    static int find(int [] arr,int idx,int n){
    if(idx>= arr.length){
    return -1;
 }
 if(arr[idx]==n){
    return idx;
  }
return find(arr,idx+1,n);
    }


    public static void main(String[] args) {
        // index return karaychay ki kontya first index la same number yeil joh user ne dilay otherwise return -1
           int arr[]={8,8,8};
        int ans=   find(arr,0,8);

        System.out.println(ans);
    }
}
