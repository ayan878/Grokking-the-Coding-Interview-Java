package binarysearch.pattern;

public class OrderAgnosticBinarySearch {

    public static int search(int[] arr,int key)
    {
        int start = 0;
        int end = arr.length - 1;
        boolean ascending = arr[0] < arr[end];
        while (start <= end){
            int mid  = start + (end - start) / 2;
            if (key == mid)return mid;
            if(ascending){
                if(key  < arr[mid]){
                    end = mid - 1;
                }
                else {
                    start = mid + 1;
                }
            }else{

                if(key  > arr[mid]){
                    end = mid - 1;
                }
                else {
                    start = mid + 1;
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(OrderAgnosticBinarySearch.search(new int[]{1, 2, 3, 4, 5, 6, 7}, 5));
    }
}
