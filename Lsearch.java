import java.util.*;
public class Lsearch {
    public static void linearsearch(int[] arr,int f){
        
        for(int i=0; i<arr.length; i++){
            if(arr[i]==f){
                System.out.println("FOUND AT POSITION: " + (i+1));
                break;
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int f = sc.nextInt();
      int[] a = {1,2,3,4,5};
      linearsearch(a,f);
    }
    
}
