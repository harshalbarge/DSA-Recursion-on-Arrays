public class revise1 {

    static String op(String s,String e) {
        if (s.isEmpty()){
            return "";

        }
        String ans=op(s.substring(1),e);
        char curr=s.charAt(0);
        if(curr!=e.charAt(0)){
            return curr+ans;
        }
        else{
            return ans;
        }



    }

    public static void main(String[] args) {
        String s="aeeeb";
        String e="e";
        String ans=op(s,e);
        System.out.println(ans);
    }
}
