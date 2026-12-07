package Java;

public class FindUnique {
    public static void main(String[] args){
        int[] arr={1,2,1,3,2,5,3};
        int unique=0;
        for(int i=0;i<arr.length;i++){
            unique^=arr[i];
        }
        System.out.println(unique);
    }
}
