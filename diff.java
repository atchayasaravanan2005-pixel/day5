package day5;

public class diff {
    static int difference(int[] arr){
    int even=0,odd=0;

    for(int x:arr){
        if(x%2==0) even+=x;
        else odd+=x;
    }
    return even-odd;
}
}
