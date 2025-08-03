public class pract1 {

    static String remove(int n,String s, String e) {



        // base case
        if (n >= s.length()) {
            return "";
        }

        // recursive work
        String smallans = remove(n + 1, s, e);
        char current = s.charAt(n);

        // self work
        if (current != e.charAt(0)) { // direct e nahi deta yet tumhi character la string br != operatior use nahi karu shakat mahanun tya e cha pahila mahanje te swatach la call kela

            return current+smallans;
        }
        else{
            return smallans;
        }
    }

//    static String remove2(String s){
//
//    }




    public static void main(String[] args) {

        String s="harry";
        String e="r";

        String answer=remove(0,s,e);
        System.out.println(answer);




    }
}
