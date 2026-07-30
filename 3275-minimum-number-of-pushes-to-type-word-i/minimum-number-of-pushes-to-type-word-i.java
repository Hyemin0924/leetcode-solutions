class Solution {
    public int minimumPushes(String word) {
        int[] count = new int[26];
        int result = 0;
        for (int i =0;i<word.length();i++){
            count[word.charAt(i)-'a'] +=1;
        } 
        Arrays.sort(count);
        for (int i =0; i < count.length;i++){
            result = result + count[count.length-i-1] * (i/8+1); 
        }
        return result;

    }
}