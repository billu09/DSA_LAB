import java.util.*;
public class RotateByK {

    public static void rotateByk(int[] a, int r){
        int n=a.length;
        int[] temp = new int[n];
        for(int i=0; i<a.length; i++){
            temp[(i+r)%n]  = a[i];
        }

        for(int i=0; i<n; i++){
            System.out.print(temp[i] + " ");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {12,13,90,100,200};
        int n = sc.nextInt();

        rotateByk(arr,n);
    }
}
