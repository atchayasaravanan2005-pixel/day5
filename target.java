package day5;

public class target {
    static boolean findElement(int[] arr,int target){
    for(int x:arr)
        if(x==target) return true;
    return false;
}
}
