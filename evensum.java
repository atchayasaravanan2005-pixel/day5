public class evensum {
    static int evenSum(int[] arr){
    int sum=0;
    for(int x:arr)
        if(x%2==0) sum+=x;
    return sum;
}
}
