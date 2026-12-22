class triplet{
    String val;int level;int idx;
    triplet(String val,int level,int idx){
        this.val=val;
        this.level=level;
        this.idx=idx;
    }
}
class Solution {
    public boolean safe(String word1,String word2){
        int diff=0;
        int i=0;
        while(i<word2.length()){
            char ch1=word1.charAt(i);char ch2=word2.charAt(i);
            if(ch1!=ch2) diff++;
            if(diff>1) return false;
            i++;
        }
        return true;
    }
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
    Queue<triplet> que=new LinkedList<>();
    HashSet<String> hs=new HashSet<>();
    que.add(new triplet(beginWord,1,-1));
    hs.add(beginWord);
    while(!que.isEmpty()){
        triplet t=que.remove();
        String word1=t.val;int level=t.level;int idx=t.idx;
        if(word1.equals(endWord)) return level;
        for(int i=0;i<wordList.size();i++){
            if(!hs.contains(wordList.get(i))){
             if(safe(word1,wordList.get(i))){
                que.add(new triplet(wordList.get(i),level+1,i));
                hs.add(wordList.get(i));
            }
            }
        }
    }
    return 0;  
    }
}