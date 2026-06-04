package day5;

public class twosum {
    static void twoSum(int[] arr,int target){
    for(int i=0;i<arr.length;i++){
        for(int j=i+1;j<arr.length;j++){
            if(arr[i]+arr[j]==target)
                System.out.println(i+" "+j);
        }
    }
}
}
