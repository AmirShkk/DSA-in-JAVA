class pair{
    String val;int level;int idx;
    pair(String val,int level){
        this.val=val;
        this.level=level;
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
    Queue<pair> que=new LinkedList<>();
    HashSet<String> hs=new HashSet<>(wordList);
    que.add(new pair(beginWord,1));
    while(!que.isEmpty()){
        pair t=que.remove();
        System.out.println(t.val);
        String word=t.val;int level=t.level;
        StringBuilder copyOfWord=new StringBuilder(word);
        if(word.equals(endWord)) return level;
        for(char ch='a';ch<='z';ch++){
            for(int i=0;i<word.length();i++){
                char ch2=copyOfWord.charAt(i);
                copyOfWord.setCharAt(i,ch);
                if(hs.contains(copyOfWord.toString())){
                    que.add(new pair(copyOfWord.toString(),level+1));
                    hs.remove(copyOfWord.toString());
                }
                copyOfWord.setCharAt(i,ch2);
            }
        }
    }
    return 0;  
    }
}