public class pract2 {
    // reverse a string
    static String reverse(int idx,String s){
        if(idx>=s.length()){
            return "";

        }
        char smallans=s.charAt(idx);
        return reverse( idx+1,s)+smallans;



    }

    public static void main(String[] args) {
        String s="harry";
        String ans=reverse(0,s);
        System.out.println(ans);
    }


}
