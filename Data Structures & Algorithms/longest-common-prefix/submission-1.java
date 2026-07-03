class Solution {
    public String longestCommonPrefix(String[] str) {
        Arrays.sort(str);
        String f=str[0];
        String l=str[str.length -1];
        int i=0;
        while(i<f.length() && i< l.length() && f.charAt(i)==l.charAt(i))
        {
            i++;
        }
        return f.substring(0,i);
        
    }
}