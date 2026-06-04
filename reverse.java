package day5;

public class reverse {
    static void reverseArray(int[] arr){
    int l=0,r=arr.length-1;

    while(l<r){
        int temp=arr[l];
        arr[l]=arr[r];
        arr[r]=temp;
        l++;
        r--;
    }
}
}
