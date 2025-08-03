public class subsequence {


//    print all the subsequence of the string

    static void printssq(String s,String current_ans){
        if (s.length()==0){
            System.out.println(current_ans);
            return;
        }
        char curr=s.charAt(0);
        String rem=s.substring(1);
        printssq(rem,current_ans+curr);
        printssq(rem,current_ans);


    }

    public static void main(String[] args) {


printssq("123432","");

    }
}

//graph ::-


//printssq("abc", "")
//├── include 'a' → printssq("bc", "a")
//│   ├── include 'b' → printssq("c", "ab")
//│   │   ├── include 'c' → printssq("", "abc") → prints "abc"
//│   │   └── exclude 'c' → printssq("", "ab") → prints "ab"
//│   └── exclude 'b' → printssq("c", "a")
//│       ├── include 'c' → printssq("", "ac") → prints "ac"
//│       └── exclude 'c' → printssq("", "a") → prints "a"
//└── exclude 'a' → printssq("bc", "")
//    ├── include 'b' → printssq("c", "b")
//    │   ├── include 'c' → printssq("", "bc") → prints "bc"
//    │   └── exclude 'c' → printssq("", "b") → prints "b"
//    └── exclude 'b' → printssq("c", "")
//        ├── include 'c' → printssq("", "c") → prints "c"
//        └── exclude 'c' → printssq("", "") → prints ""
