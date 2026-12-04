

class Twitter {

    record TweetInfo(int tweetId, long time) {}

    HashMap<Integer, List<TweetInfo>> tweets;
    HashMap<Integer, HashSet<Integer>> followers;

    long time = 0;

    public Twitter() {
        tweets = new HashMap<>();
        followers = new HashMap<>();
    }

    // Post a tweet
    public void postTweet(int userId, int tweetId) {

        time++;

        tweets.putIfAbsent(userId, new ArrayList<>());

        tweets.get(userId).add(
            new TweetInfo(tweetId, time)
        );
    }

    // Get up to 10 most recent tweets
    public List<Integer> getNewsFeed(int userId) {

        List<Integer> latestTweets = new ArrayList<>();

        PriorityQueue<TweetInfo> maxHeap =
            new PriorityQueue<>(
                (a, b) -> Long.compare(b.time(), a.time())
            );

        // Add the user's own tweets
        if (tweets.containsKey(userId)) {
            maxHeap.addAll(tweets.get(userId));
        }

        // Add tweets from followed users
        if (followers.containsKey(userId)) {

            for (int followeeId : followers.get(userId)) {

                if (tweets.containsKey(followeeId)) {
                    maxHeap.addAll(tweets.get(followeeId));
                }
            }
        }

        // Retrieve up to 10 newest tweets
        while (!maxHeap.isEmpty() && latestTweets.size() < 10) {

            TweetInfo info = maxHeap.poll();

            latestTweets.add(info.tweetId());
        }

        return latestTweets;
    }

    // Follow another user
    public void follow(int followerId, int followeeId) {

        if (followerId == followeeId) {
            return;
        }

        followers.putIfAbsent(followerId, new HashSet<>());

        followers.get(followerId).add(followeeId);
    }

    // Unfollow another user
    public void unfollow(int followerId, int followeeId) {

        if (followers.containsKey(followerId)) {
            followers.get(followerId).remove(followeeId);
        }
    }
}
