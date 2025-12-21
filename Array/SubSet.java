/**
 * Problem - given 2 sorted array find if the arr2 is a subset/subarray of arr1
 */


public class SubSet {
    public static void main(String[] args) {
        //pass
        System.out.println(solution(new int[] {1,2,3,4,5}, new int[] {1,2,4}));
        //fail
        System.out.println(solution(new int[] {1,2,3,4,5,11}, new int[] {1,2,9}));
        //edge-1
        System.out.println(solution(new int[] {1,2,3,4,5}, new int[] {1,2,9}));
        //edge-2
        System.out.println(solution(new int[] {1,2,3,4,5}, new int[] {1,4,4}));
    }

    public static boolean solution(int[] nums1 , int[] nums2) {
        int i = 0 , j = 0;
        while (i < nums1.length && j < nums2.length) {
            if(nums1[i] == nums2[j]) {
                i++;
                j++;
            } else if(nums1[i] > nums2[j]) {
                return false;
            } else {
                i++;
            }
        }
        return j == nums2.length;
    }
}
