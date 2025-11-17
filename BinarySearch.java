import java.util.*;
public class BinarySearch{

    public static void binarySearch(int[] a, int t){
        int left=0;
        int right = a.length-1;
        while(left<right){
            int mid = (left+right)/2;
            if(t<a[mid]){
                right=mid;
            }
            else if(t>a[mid]){
                left=mid;
            }
            else if(t==a[mid]){
                System.out.println("found at index" + (mid+1));
                return;
            }
            else{
                System.out.println("not found");
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,14,19,22,99,105};
        int t =4;

        binarySearch(arr,t);
        
    }
}