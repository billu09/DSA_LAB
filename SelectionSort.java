import java.util.Scanner;

public class SelectionSort {

    public static void selectionSort(int[] a){
        for(int i=0; i<a.length; i++){
            int min = i;
            for(int j=i+1; j<a.length; j++){
                if(a[j]<a[min]){
                    min=j;
                }
            }
            if(min!=i){
                int temp = a[i];
                a[i]=a[min];
                a[min]=temp;
            }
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
        selectionSort(arr);
    }
}
