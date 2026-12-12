class Solution {
    public String reorganizeString(String s) {
        int [] freq = new  int[26];
        char [] ch = s.toCharArray();
        for(int i=0; i<ch.length; i++) {
            freq[ch[i] - 'a']++;
        }
        int max = 0, letter = 0;
        for(int i=0; i<freq.length; i++) {
            if(freq[i] > max) {
                max = freq[i];
                letter = i;
            }
        }
        if(max > (s.length() + 1) /2) return "";
        char [] res = new char[s.length()];

        // fill all the evn places with majority character
        int idx = 0;
        while(freq[letter]-- > 0) {
            res[idx] = (char) (letter + 'a');
            idx += 2;
        }

        // fill the remaining characters
        for(int i=0; i<freq.length; i++) {
            while(freq[i]-- > 0) {
                if(idx >= res.length) idx = 1;
                res[idx] = (char)(i + 'a');
                idx += 2;
            }
        }
        return String.valueOf(res);
    }
}