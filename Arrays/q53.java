/*
152. Reverse Pairs
Given an integer array nums. Return the number of reverse pairs in the array.

An index pair (i, j) is called a reverse pair if:

0 <= i < j < nums.length
nums[i] > 2 * nums[j]
Example 1:
Input: nums = [6, 4, 1, 2, 7]

Output: 3

Explanation:

The reverse pairs are:

(0, 2) : nums[0] = 6, nums[2] = 1, 6 > 2 * 1

(0, 3) : nums[0] = 6, nums[3] = 2, 6 > 2 * 2

(1, 2) : nums[1] = 4, nums[2] = 1, 4 > 2 * 1

Example 2:
Input: nums = [5, 4, 4, 3, 3]

Output: 0

Explanation:

No pairs satisfy both the conditons.
*/
package Arrays;

public class q53 {

    static class Solution {

        static void merge(int arr[], int l, int m, int r) {

            int n1 = m - l + 1;
            int n2 = r - m;

            int L[] = new int[n1];
            int R[] = new int[n2];

            for (int i = 0; i < n1; i++)
                L[i] = arr[l + i];

            for (int j = 0; j < n2; j++)
                R[j] = arr[m + 1 + j];

            int i = 0, j = 0;
            int k = l;

            while (i < n1 && j < n2) {

                if (L[i] <= R[j]) {
                    arr[k] = L[i];
                    i++;
                }
                else {
                    arr[k] = R[j];
                    j++;
                }
                k++;
            }

            while (i < n1) {
                arr[k] = L[i];
                i++;
                k++;
            }

            while (j < n2) {
                arr[k] = R[j];
                j++;
                k++;
            }
        }

        int countinverse(int[] arr, int start, int mid, int end) {

            int right = mid + 1;
            int cnt = 0;

            for (int i = start; i <= mid; i++) {

                while (right <= end &&
                       (long) arr[i] > 2L * arr[right]) {
                    right++;
                }

                cnt += right - (mid + 1);
            }

            return cnt;
        }

        int mergeSort(int arr[], int l, int r) {

            if (l >= r) {
                return 0;
            }

            int m = l + (r - l) / 2;

            int cnt = 0;

            cnt += mergeSort(arr, l, m);
            cnt += mergeSort(arr, m + 1, r);

            cnt += countinverse(arr, l, m, r);

            merge(arr, l, m, r);

            return cnt;
        }

        public int reversePairs(int[] nums) {

            return mergeSort(nums, 0, nums.length - 1);
        }
    }

    public static void main(String[] args) {

        int arr[] = {1, 3, 2, 3, 1};

        Solution obj = new Solution();

        int ans = obj.reversePairs(arr);

        System.out.println("Reverse Pairs: " + ans);
    }
}
