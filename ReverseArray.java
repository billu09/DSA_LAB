import java.util.*;
public class ReverseArray {

    public static void revArray(int[] a){
        int[] temp = new int[a.length];
        int count=0;
        for(int i=a.length-1; i>=0; i--){
            temp[count]=a[i];
            count++;
        }
        for(int i=0; i<temp.length; i++){
            System.out.print(temp[i] + " ");
        }
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("ENTER THE SIZE OF ARRAY: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("ENTER ELEMENTS: ");
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        revArray(arr);
    }
}
