package day5;

public class maximum {
    static int maxElement(int[] arr){
    int max=arr[0];
    for(int x:arr)
        if(x>max) max=x;
    return max;
}
}
