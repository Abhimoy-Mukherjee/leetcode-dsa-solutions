class Solution {
    public String replaceDigits(String s) {
        String res="";
        char ch;
        for(int i=0;i<s.length();i++)
        {
            if(i%2!=0)
                ch=shift(s.charAt(i-1),Integer.parseInt(s.substring(i,i+1)));
            else
                ch=s.charAt(i);
            res+=ch;
        }
        return res;
    }
    public char shift (char ch, int x){
        return (char)(ch+x);
    }
}