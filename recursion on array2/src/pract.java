public class pract {


    static boolean   find(int[] arr,int n,int x){
        if(n== arr.length){
            return false;

        }
      if(arr[n]==x) {

          return true;
      }
      return find(arr,n+1,x);

    }

    public static void main(String[] args) {


        // given element x array madhe present ahe ki nahi

     int [] arr={1,2,3,4,5,3,2,12,3};
     boolean ans=find(arr,0,12);
        System.out.println(ans);


    }
}
