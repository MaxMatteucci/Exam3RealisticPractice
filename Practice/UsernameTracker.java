package Practice;

import java.util.HashMap;
import java.util.Map;

public class UsernameTracker {
    private Map<String,Integer> usernameMap=new HashMap<>();

    

    public UsernameTracker() {
        usernameMap=new HashMap<>();
    }



    public void addLogin(String username) {
        if (usernameMap.containsKey(username)) {
            usernameMap.put(username, usernameMap.get(username)+1);
        }
        else {
            usernameMap.put(username, 1);}

        }

    

    public int getLoginCount(String username) {
        if (usernameMap.containsKey(username)) {
            return usernameMap.get(username);
        }
        else {
            return 0;
        }


    }

    public boolean hasUser(String username) {
        if (usernameMap.containsKey(username)) {
            return true;
        }
        else {
            return false;
        }}

    

    public int totalUsers() {
        return usernameMap.size();}


        public static void main(String[] args) {
            UsernameTracker newTracker = new UsernameTracker();
            newTracker.getLoginCount("max");
            
        }

        

    }


        

        
        

    

    

    

