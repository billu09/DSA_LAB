import java.util.*;
public class QuickSort{

    public static void quickSort(int[] arr, int l, int h){
        if(l<h){
            int pivot = part(arr, l,h);
            quickSort(arr, l, pivot-1);
            quickSort(arr, pivot+1, h);
        }  
    } 

    public static int part(int[] arr, int l, int h){
        int i=l;
        int j=h;
        int p=arr[i];
        while(i<j){
            while(arr[i]<p){
                i++;
            }
            while(arr[j]>p){
                j--;
            }
            if(i<j){
                int temp = arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
        }
        int temp1 = p;
        p=arr[j];
        arr[j]=temp1;

        return j;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        int l=0;
        int h= arr.length-1;
        quickSort(arr,l,h);
        for(int i=0;i<=h; i++){
            System.out.print(arr[i] + " ");
        }
    }
}