package GREEDY;
import java.util.*;

public class first {

    //min platform rqrd problem
    public static int minPlatforms(int arr[], int dep[], int n) {
        Arrays.sort(arr);
        Arrays.sort(dep);
        int platform_needed = 1, result = 1;
        int i = 1, j = 0;
        while (i < n && j < n) {
            if (arr[i] <= dep[j]) {
                platform_needed++;
                i++;
            } else if (arr[i] > dep[j]) {
                platform_needed--;
                j++;
            }
            if (platform_needed > result) {
                result = platform_needed;
            }
        }
        return result;
    }
    public static void main(String[] args) {
        int arr[] = {9, 10, 11, 12, 13};
        int dep[] = {12, 13, 14, 15, 16};
        int n = arr.length;
        System.out.println("Minimum number of platforms required: " + minPlatforms(arr, dep, n));
    }
    
}
