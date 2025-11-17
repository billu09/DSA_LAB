import java.util.*;
public class SecondLargest {

    public static void secondLargest(int[] a){
        int max = a[0];
        int secondmax = a[0];
        for(int i=0 ; i<a.length; i++){
            if(a[i]>max){
                max=a[i];
            }
        }
        for(int i=0; i<a.length; i++){
            if(a[i]<max && a[i]>=secondmax){
                secondmax=a[i];
            }
        }
        System.out.println(max);
        System.out.println(secondmax);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER SIZE OF ARRAY: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("ENTER ELEMENTS: ");
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }

        secondLargest(arr);


    }
    
}
