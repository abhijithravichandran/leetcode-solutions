
class Solution {
    public boolean isPrefixString(String s, String[] words) {

        int r = s.length();
        int c = words.length;

        if(r == 0 || c == 0 || r < words[0].length())
            return false;

        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < c; i++){

            for(int k = 0; k < words[i].length(); k++){
                char ch = words[i].charAt(k);
                sb.append(ch);
            }

            if(sb.length() > r) return false;

            if(sb.length() == r){
                return sb.toString().equals(s);
            }
        }

        return false;
    }
}
