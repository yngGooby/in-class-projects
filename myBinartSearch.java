public class myBinartSearch {
    public int binarySearch(int[] inputArr, int key){
        int start = 0;
        int end = inputArr.length;
        while (start <= end){
            int mid = (start + end) / 2;
            if (key == inputArr[mid]){
                return mid;
            }
            if (key < inputArr[mid]){
                end = mid;
            }
            else {
                start = mid + 1;
            }
        }
        return -1;
    }
    public static void main(String[] args){
        myBinartSearch mbs = new myBinartSearch();
        int[] arr = {2,4,6,8,10,12,14,16};
        System.out.println("Key 14's position: " +  mbs.binarySearch(arr, 14));
        int[] arr1 = {6, 34, 78, 123, 432, 900};
        System.out.println("Key 432's position: " + mbs.binarySearch(arr1,432));
    }


}

//int start = 0;
//int end = inputArr.length;
//public int recursionLoop(int start, int end, int finish){
//    if (start < end){
//        int mid = start + (end - start) / 2;
//    }
//}