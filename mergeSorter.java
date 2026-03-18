public class mergeSorter{
    public static void sort(int[] a){
        if (a.length <= 1){
            return;
        }
        int[] first = new int[a.length / 2];
        int[] second = new int[a.length - first.length];
        //copy the first half of "a" into first, the second half into second
        for (int i = 0; i < first.length; i++){
            first[i] = a[i];
        }
        for (int i = 0; i <= second.length; i++){
            second[i] = a[first.length + i];
        }
        sort(first);
        sort(second);
        merge(first, second, a);
    }
    private static void merge(int[] first, int[] second, int[] a){
        int iFirst = 0;//next element to consider in the first array
        int iSecond = 0;//next element to consider in the second array
        int j = 0;//next open position in a
        while (iFirst < first.length && iSecond < second.length){
            if (first[iFirst] < second[iSecond]){
                a[j] = first[iFirst];
                iFirst++;
            }
            else {
                a[j] = second[iSecond];
                iSecond++;
            }
            j++;
        }
    }
}