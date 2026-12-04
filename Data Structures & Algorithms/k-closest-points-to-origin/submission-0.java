


class Solution {

    public int[][] kClosest(int[][] points, int k) {

        // Step 1: Max-Heap based on squared distance
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>(
            (a, b) -> {
                long distanceA =
                    (long) a[0] * a[0] + (long) a[1] * a[1];

                long distanceB =
                    (long) b[0] * b[0] + (long) b[1] * b[1];

                return Long.compare(distanceB, distanceA);
            }
        );

        // Step 2: Keep only K closest points
        for (int[] point : points) {

            maxHeap.offer(point);

            if (maxHeap.size() > k) {
                maxHeap.poll();
            }
        }

        // Step 3: Extract remaining K points
        int[][] result = new int[k][2];

        for (int i = 0; i < k; i++) {
            result[i] = maxHeap.poll();
        }

        return result;
    }
}
