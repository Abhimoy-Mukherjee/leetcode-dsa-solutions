class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder s1=new StringBuilder();
        for(String i:words)
        {
            s1.append(i);
            if(s1.length()>s.length())
                return false;
            if(s1.toString().equals(s))
                return true;
        }
        return false;
    }
}