

class Solution {

    record Node(char task, int frequency) {}

    record Cooldown(Node node, int readyTime) {}

    public int leastInterval(char[] tasks, int n) {

        HashMap<Character, Integer> taskFrequency =
                new HashMap<>();

        for (char task : tasks) {
            taskFrequency.put(
                task,
                taskFrequency.getOrDefault(task, 0) + 1
            );
        }

        PriorityQueue<Node> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(
                b.frequency(), a.frequency()
            )
        );

        for (Map.Entry<Character, Integer> entry
                : taskFrequency.entrySet()) {
            pq.offer(new Node(
                entry.getKey(), entry.getValue()
            ));
        }

        Queue<Cooldown> parking = new ArrayDeque<>();

        int totalCpuCyclesNeeded = 0;

        while (!pq.isEmpty() || !parking.isEmpty()) {

            totalCpuCyclesNeeded++;

            // FIRST: Release tasks from cooldown
            while (!parking.isEmpty() &&
                   parking.peek().readyTime()
                       <= totalCpuCyclesNeeded) {

                pq.offer(parking.poll().node());
            }

            // SECOND: Execute one available task
            if (!pq.isEmpty()) {

                Node node = pq.poll();
                int remaining = node.frequency() - 1;

                // THIRD: Park only if executions remain
                if (remaining > 0) {
                    parking.offer(new Cooldown(
                        new Node(node.task(), remaining),
                        totalCpuCyclesNeeded + n + 1
                    ));
                }
            }
        }

        return totalCpuCyclesNeeded;
    }
}
