import java.util.Scanner;

public class MergeSort {

    public static void mergeSort(int[] arr, int l, int h){
        if(l<h){
            int mid = (l+h)/2;
            mergeSort(arr,l,mid);
            mergeSort(arr, mid+1, h);
            merge(arr, l, mid, h);
        }
    }

    public static void merge(int[] arr, int l, int m, int h){
        int i=l;
        int j=m+1;
        int k=0;
        int[] temp = new int[h-l+1];
        while(i<=m && j<=h){
            if(arr[i]<arr[j]){
                temp[k]=arr[i];
                i++;
            }
            else{
                temp[k]=arr[j];
                j++;
            }
            k++;
        }

        while(i<=m){
            temp[k]=a[i];
            k++;i++;
        }
        while(j<=h){
            temp[k]=arr[j];;
            k++; j++;
        }

        for(k=0, i=l; k<=arr.length; k++, i++){
            arr[i]=temp[k];
        }
    }
   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        int l =0; 
        int h= arr.length-1;
        mergerSort(arr,l,h);
        for(int i=0; i<n; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
