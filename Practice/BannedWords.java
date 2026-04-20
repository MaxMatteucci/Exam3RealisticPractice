package Practice;

import java.util.Set;
import java.util.HashSet;

public class BannedWords {
    private Set<String> bannedWords;

    public BannedWords() {
        bannedWords=new HashSet<>();

    }

    public void addWord(String word) {
        word=word.toLowerCase();
        bannedWords.add(word); //set auto removes so it will do nothing.
    }

    public boolean isBanned(String word) {
        word=word.toLowerCase();

        if (bannedWords.contains(word)) {
            return true;
        }
        else {
            return false;
        }
    }

    public boolean removeWord(String word) {
        word=word.toLowerCase();

        if (bannedWords.contains(word)) {
            bannedWords.remove(word);
            return true;
        }
        else {
            return false;
        }
    }

    public int totalBanned() {
        return bannedWords.size();
    }

    public static void main(String[] args) {
        BannedWords bw=new BannedWords();

        bw.addWord("Trump");
        bw.addWord("Hitler");

        System.out.println(bw.totalBanned());
         System.out.println(bw.isBanned("Trump"));
         System.out.println(bw.removeWord("Trump"));
         System.out.println(bw.isBanned("Trump"));

    }

    
    
}
