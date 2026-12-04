
class Solution {
    public double[] medianSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        double[] ans = new double[n - k + 1];

        TreeMap<Integer, Integer> left = new TreeMap<>();
        TreeMap<Integer, Integer> right = new TreeMap<>();

        int leftSize = 0, rightSize = 0;

        for (int i = 0; i < n; i++) {

            int num = nums[i];

            if (left.isEmpty() || num <= left.lastKey()) {
                left.put(num, left.getOrDefault(num, 0) + 1);
                leftSize++;
            } else {
                right.put(num, right.getOrDefault(num, 0) + 1);
                rightSize++;
            }

            if (i >= k) {
                int old = nums[i - k];

                if (left.containsKey(old)) {
                    remove(left, old);
                    leftSize--;
                } else {
                    remove(right, old);
                    rightSize--;
                }
            }

            while (leftSize > rightSize + 1) {
                int x = left.lastKey();
                remove(left, x);
                leftSize--;

                right.put(x, right.getOrDefault(x, 0) + 1);
                rightSize++;
            }

            while (leftSize < rightSize) {
                int x = right.firstKey();
                remove(right, x);
                rightSize--;

                left.put(x, left.getOrDefault(x, 0) + 1);
                leftSize++;
            }

            if (i >= k - 1) {
                if (k % 2 == 1) {
                    ans[i - k + 1] = left.lastKey();
                } else {
                    ans[i - k + 1] =
                        ((long) left.lastKey() + right.firstKey()) / 2.0;
                }
            }
        }

        return ans;
    }

    private void remove(TreeMap<Integer, Integer> map, int x) {
        if (map.get(x) == 1) {
            map.remove(x);
        } else {
            map.put(x, map.get(x) - 1);
        }
    }
}
