class Solution {

    record TaskDetail(char task, int cycleNumber, int frequency) {}

    public int leastInterval(char[] tasks, int n) {

        HashMap<Character, Integer> taskCount = new HashMap<>();

        // Step 1: Count frequencies
        for (char c : tasks) {
            taskCount.put(c, taskCount.getOrDefault(c, 0) + 1);
        }

        // Step 2: Max-Heap based on remaining frequency
        PriorityQueue<Map.Entry<Character, Integer>> maxHeap =
            new PriorityQueue<>((a, b) -> {
                return Integer.compare(b.getValue(), a.getValue());
            });

        for (Map.Entry<Character, Integer> task : taskCount.entrySet()) {
            maxHeap.offer(task);
        }

        // Step 3: Cooldown queue
        Queue<TaskDetail> queue = new ArrayDeque<>();

        int cycle = 0;

        // Step 4: Process until all tasks are complete
        while (!maxHeap.isEmpty() || !queue.isEmpty()) {

            cycle++;

            // Execute a task only if one is available
            if (!maxHeap.isEmpty()) {

                Map.Entry<Character, Integer> task = maxHeap.poll();

                int remainingFrequency = task.getValue() - 1;

                if (remainingFrequency > 0) {
                    queue.offer(
                        new TaskDetail(
                            task.getKey(),
                            cycle,
                            remainingFrequency
                        )
                    );
                }
            }

            // Return tasks whose cooldown has finished
            if (!queue.isEmpty() &&
                cycle - queue.peek().cycleNumber() >= n) {

                TaskDetail readyTask = queue.poll();

                maxHeap.offer(
                    new AbstractMap.SimpleEntry<>(
                        readyTask.task(),
                        readyTask.frequency()
                    )
                );
            }
        }

        return cycle;
    }
}
