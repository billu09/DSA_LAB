import java.util.*;

public class BalancedParanthesis {
    static boolean checkParanthesis(String s){
        Stack<Character> stk = new Stack<>();
        for(char ch : s.toCharArray()){
            if(ch=='(' || ch =='{' || ch=='['){
                stk.push(ch);
            }
            else if( ch==')' || ch=='}' || ch==']'){
                if(stk.isEmpty()){
                    return false;
                }
                char top = stk.pop();
                if(ch=='(' && top!=')' || ch=='{' && top!='}' || ch=='[' && top!=']'){
                    return false;
                }
            }
        }
        return stk.isEmpty();
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        if(checkParanthesis(str)){
            System.out.println("balanced");
        }      
        else{
            System.out.println("not balanced");
        }
    }
}
