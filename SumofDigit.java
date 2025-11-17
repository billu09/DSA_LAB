import java.util.*;
public class SumofDigit {
    static int sumOf(int num){
        if(num==0){
            return 0;
        }
        return (num%10) + sumOf(num/10);

    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n = sc.nextInt();
        int v =sumOf(n);
        System.out.println(v);
    }
}
