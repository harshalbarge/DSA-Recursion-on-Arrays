import java.util.ArrayList;

public class revise {



    static ArrayList<String> harry(String s){
        ArrayList<String> ans=new ArrayList<>();
        if(s.length()==0){
            ans.add("");
            return ans;
        }

        char curr=s.charAt(0);
        ArrayList<String> smallans=harry(s.substring(1));
        for(String ss:smallans){
            ans.add(ss);
            ans.add(curr+ss);
        }
        return ans;


    }
    public static void main(String[] args) {
        ArrayList<String> answer=new ArrayList<>();
        String s="harshal";
        answer=harry(s);
        System.out.println(answer);


    }
}
