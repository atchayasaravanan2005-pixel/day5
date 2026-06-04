package day5;

public class oddsum {
   static int oddSum(int[] arr){
    int sum=0;
    for(int x:arr)
        if(x%2!=0) sum+=x;
    return sum;
} 
}
