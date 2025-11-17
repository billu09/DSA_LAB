import java.util.Scanner;

public class InsertionSort {

    public static void insertionSort(int[] a){
        for(int i=1; i<a.length; i++){
            int j=i-1;
            int temp= a[i];
            while(j>=0 && a[j]>temp){
                a[j+1]=a[j];
                j--;
            }
            a[j+1]=temp;
        }
        for(int i=0; i<a.length; i++){
            System.out.print(a[i] + " ");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        insertionSort(arr);
    }
}
