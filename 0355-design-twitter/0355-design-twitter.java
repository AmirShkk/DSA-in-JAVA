class Tweet implements Comparable<Tweet>{
    int tweetId;int timeCounter;
    Tweet(int tweetId,int timeCounter){
       this.tweetId=tweetId;
       this.timeCounter=timeCounter;
    } 
    public int compareTo(Tweet other){
        return other.timeCounter-this.timeCounter;
    }
}
class User{
    int userId;
    List<Tweet> tweetOfUser;
    HashSet<Integer> followers;
    User(int userId){
        this.userId=userId;
        tweetOfUser=new ArrayList<>();
        followers=new HashSet<>();
    }
    void addTweet(Tweet T){
        tweetOfUser.add(0,T);
    }
    void follows(int followeeId){
        followers.add(followeeId);
    }
    void unfollows(int followeeId){
        followers.remove(followeeId);
    }
}
class Twitter {
    HashMap<Integer,User> userMap=new HashMap<>();
    int timeCounter=0;
    public Twitter() {
    }
    public void postTweet(int userId, int tweetId) {
        if(!userMap.containsKey(userId)){
            User user=new User(userId);
            userMap.put(userId,user);
        }
        User user=userMap.get(userId);
        user.addTweet(new Tweet(tweetId,timeCounter));
        timeCounter++;
    }
    
    public List<Integer> getNewsFeed(int userId) {
        List<Integer> feed=new ArrayList<>();
        if(!userMap.containsKey(userId)) return feed;
        PriorityQueue<Tweet> pq=new PriorityQueue<>();
        User user=userMap.get(userId);
        List<Tweet> ls=user.tweetOfUser;
        for(int follower:user.followers){
            int count=0;
            for(Tweet t:userMap.get(follower).tweetOfUser){
                  pq.add(t);
                  count++;
                  if(count==10) break;
            }
        }
        int count=0;
        ;
        for(Tweet t:userMap.get(userId).tweetOfUser){
            pq.add(t);
            count++;
            if(count==10) break;
        }
        System.out.println();
        count=0;
        while(!pq.isEmpty()){
            Tweet t=pq.remove();
            int tweetId=t.tweetId;
            feed.add(tweetId);
            count++;
            if(feed.size()==10) break;
        }
        return feed;
    }
    
    public void follow(int followerId, int followeeId) {
      if(!userMap.containsKey(followerId)){
        User user=new User( followerId);
        userMap.put(followerId,user);
      }
      if(!userMap.containsKey(followeeId)){
        User user=new User(followeeId);
        userMap.put(followeeId,user);
      }
      userMap.get(followerId).followers.add(followeeId);    
    }
    
    public void unfollow(int followerId, int followeeId) {
          if(!userMap.containsKey(followerId)) return;
          if(!userMap.containsKey(followeeId)) return;
          userMap.get(followerId).followers.remove(followeeId);    
    }
}


/**
 * Your Twitter object will be instantiated and called as such:
 * Twitter obj = new Twitter();
 * obj.postTweet(userId,tweetId);
 * List<Integer> param_2 = obj.getNewsFeed(userId);
 * obj.follow(followerId,followeeId);
 * obj.unfollow(followerId,followeeId);
 */