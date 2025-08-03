public class revise1 {

   static  void op(String s,String curr_ans){

       if(s.length()==0){
           System.out.println(curr_ans);
           return;

       }
// choices gheilach lagnar ya prashnala

       char curr=s.charAt(0);
       op(s.substring(1),curr_ans);  // include nahi kela current char la
       op(s.substring(1),curr_ans+curr); // hita include kelay current char la



   }
    public static void main(String[] args) {

op("abc","");
    }
}
