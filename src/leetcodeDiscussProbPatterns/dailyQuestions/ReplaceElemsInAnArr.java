package leetcodeDiscussProbPatterns.dailyQuestions;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class ReplaceElemsInAnArr {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 4, 6};
        int[][] operations = new int[][]{{1, 3}, {4, 7}, {6, 1}};
        System.out.println(Arrays.toString(arrayChange(nums, operations)));
        System.out.println("2nd Method output : ");
        System.out.println(Arrays.toString(arrayChangeI(nums, operations)));
    }

    // Hash Table + Forward Traversal

    /// Let n and m be the lengths of the arrays nums and operations, respectively.
    ///
    /// Time complexity: O(n+m).
    ///
    /// Building the hash table pos takes O(n) average time. Processing each of the m operations performs an average O(1) lookup, deletion, and insertion in pos along with an O(1) array update, taking O(m) average time in total.
    ///
    /// Space complexity: O(n).
    ///
    /// The hash table pos initially stores n entries. Because each operation removes the old value x before inserting the new value y, the hash table always holds n entries, requiring O(n) auxiliary space.
    static int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        Map<Integer, Integer> pos = new HashMap<>();
        for (int i = 0; i < n; i++) {
            pos.put(nums[i], i);
        }

        for (int[] op : operations) {
            int x = op[0],
                    y = op[1];
            int index = pos.get(x);
            nums[index] = y;
            pos.remove(x);
            pos.put(y, index);
        }

        return nums;
    }

    // Hash Table + Reverse Traversal

    /// Let n and m be the lengths of the arrays nums and operations, respectively.
    ///
    /// Time complexity: O(n+m).
    ///
    /// Traversing the m operations in reverse performs O(1) average-time hash table lookups and updates per operation, taking O(m) average time. Updating the n elements of nums performs one O(1) average-time hash table lookup per element, taking O(n) average time.
    ///
    /// Space complexity: O(m).
    ///
    /// During the reverse traversal over m operations, at most one entry is inserted into trans per operation, so the hash table uses at most O(m) auxiliary space.
    static int[] arrayChangeI(int[] nums, int[][] operations) {
        Map<Integer, Integer> trans = new HashMap<>();
        int m = operations.length;
        for (int i = m - 1; i >= 0; --i) {
            int x = operations[i][0],
                    y = operations[i][1];
            // trans.put(x, trans.containsKey(y) ? trans.get(y) : y);
            trans.put(x, trans.getOrDefault(y, y));

        }

        for (int i = 0; i < nums.length; i++) {
            if (trans.containsKey(nums[i])) {
                nums[i] = trans.get(nums[i]);
            }
        }
        return nums;
    }
}
