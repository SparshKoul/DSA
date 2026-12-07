package zpa;
import java.util.*;

public class fa {
    public static void main(String[] args) {
        //ranged addition and max val
        // Scanner sc = new Scanner(System.in);
        // int  n = sc.nextInt();
        // int q = sc.nextInt();
        // int[] arr = new int[n];
        
        // for(int i=0;i<q;i++){
        //     int l = sc.nextInt();
        //     int r = sc.nextInt();
        //     int val = sc.nextInt();
            
        //     for(int j=l;j<=r;j++){
        //         arr[j]+=val;
        //     }
        // }

        // int maxVal = Integer.MIN_VALUE;
        // for(int i=0;i<n;i++){
        //     maxVal = Math.max(maxVal, arr[i]);  
        // }
        // System.out.println(maxVal);



        //q2 Range Sum Query Without Recalculation

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        int prefix[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        prefix[0] = arr[0];
        for(int i=1;i<n;i++){
            prefix[i] = prefix[i-1] + arr[i];
        }

        int q = sc.nextInt();
        for(int i=0;i<q;i++){
            int l = sc.nextInt();
            int r = sc.nextInt();
            long sum = prefix[r] - (l > 0 ? prefix[l-1] : 0);
            System.out.println(sum);

            
        }








        
    }
    
}
