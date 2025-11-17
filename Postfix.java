import java.util.*;

public class Postfix {

    static void psotfixRes(String[] a){
        Stack<Integer> stk = new Stack<>();
        for(String s : a){
            if(s.equals("+")){  //   5 4 / * 2 12 - +
                stk.push(stk.pop() + stk.pop());
            }
            else if(s.equals("-")){
                int n1 = stk.pop();
                int n2 = stk.pop();
                stk.push(n2-n1);
            }
            else if(s.equals("*")){
                stk.push(stk.pop()*stk.pop());
            }
            else if(s.equals("/")){
                int b = stk.pop();
                int c = stk.pop();
                stk.push(c/b);
            }
            else{
                stk.push(Integer.parseInt(s));
            }
        }
        System.out.println(stk.pop());
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String[] arr = s.split(" ");

        psotfixRes(arr);
    }
}
