class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String current ="";
        for ( int i =0; i< words.length;i++){
            current = current +words[i];

            if( current.equals(s)){
                return true;
            }
        }
        return false;
    }
}