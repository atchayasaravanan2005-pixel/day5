package day5;

public class mininum {
    static int minElement(int[] arr){
    int min=arr[0];

    for(int x:arr)
        if(x<min) min=x;

    return min;
}
}
