public class MisingNumber {
    public static void missingNumber(int[] arr){
        for(int i=0; i<arr.length-1; i++){
            if(arr[i]!=(arr[i+1]-1)){
                System.out.println("missing number is : " + (arr[i]+1));
                break;
            }
        }
    }
    public static void main(String[] args) {
        int[] arr ={99,101,102,103};
        missingNumber(arr);
    }
}
