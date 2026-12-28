class Solution {
    public int maxVowels(String s, int k) {

        int cnt = 0;

        for(int i = 0; i < k; i++) {
            char ch = s.charAt(i);

            if(isVowel(ch)) cnt++;
        }

        int max = cnt;

        for(int i = k; i < s.length(); i++) {

            if(isVowel(s.charAt(i-k))) cnt--;

            if(isVowel(s.charAt(i))) cnt++;

            max = Math.max(max, cnt);
        }

        return max;
    }

    public boolean isVowel(char ch) {
        return ch == 'a' || ch == 'e' || ch == 'i' ||
               ch == 'o' || ch == 'u';
    }
}