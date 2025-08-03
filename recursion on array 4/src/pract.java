import java.util.ArrayList;

public class pract {
   // if you have given string of size n then total subsequences generated are  2 to power n
    // subsequence mahanje string che substring but witout chnaging order

//    for eg:- inp=abc   //output:-a,ab,abc,b,bc,c,ac," "  asa


    // question is:- return all subsequences of a string in an arraylist



    static ArrayList<String> returnssq(String s){
        ArrayList<String> ans= new ArrayList<>();
        // base case

        if(s.length()== 0){
            ans.add("");
            return ans;
        }

        //recursive work

        char current=s.charAt(0);

        ArrayList<String>smallans=returnssq(s.substring(1));

        // self work
        for(String ss: smallans){
            ans.add(ss);
            ans.add(current+ss);

        }
        return ans;




    }

    public static void main(String[] args) {


        ArrayList<String>Answer=returnssq("abc");
        for(String ss: Answer){
            System.out.println(ss);
        }





        // recursive tree



        //returnssq("abc")
        //  -> current = 'a'
        //  -> smallans = returnssq("bc")
        //
        //    returnssq("bc")
        //      -> current = 'b'
        //      -> smallans = returnssq("c")
        //
        //        returnssq("c")
        //          -> current = 'c'
        //          -> smallans = returnssq("")
        //
        //            returnssq("") → returns [""]
        //          -> ans = ["", "c"]
        //
        //      -> ans = ["", "c", "b", "bc"]
        //
        //  -> ans = ["", "c", "b", "bc", "a", "ac", "ab", "abc"]

    }
}
