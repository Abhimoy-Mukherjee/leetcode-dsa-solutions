class Solution {
    public String reverseWords(String s) {
        s=s.trim();
        s=s+" ";
        String res="";
        String word="";
        for(int i=0;i<s.length();i++)
        {
            word+=s.charAt(i);
            if(s.charAt(i)==' ')
            {
                word=word.trim();
                if(word.equals(""))
                    continue;
                res=word+" "+res;
                word="";
            }
        }
        return res.trim();
    }
}