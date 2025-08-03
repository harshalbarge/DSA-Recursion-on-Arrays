import java.util.Scanner;
public class string_method {


    public static void main(String[] args) {

        //string method(substring)
        Scanner sc=new Scanner(System.in);
//        String s= sc.nextLine();
//        System.out.println(s.substring(1,5)); // first and last index gheta ani 2 pasun 4 paryant che element show karta
           // index 1,2,3,4 dakhavta substring of given straing


        // question :- remove alll occurances of "a" from acabx
        //eg :- input:-saas ,output:- ss


           String ans="";
         String s="acabx";
         for(int i=0;i<s.length();i++){
             if(s.charAt(i) != 'a'){
                 ans +=s.charAt(i);
             }
         }
        System.out.println(ans);

    }
}
