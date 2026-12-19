class Solution {
    public boolean isPrefixString(String s, String[] words) {
        ArrayList<String> a=new ArrayList<>();
        for(int i=0;i<words.length;i++){
            a.add(words[i]);
            if (String.join("",a).equals(s))return true;
        }
        return false;
    }
    
}