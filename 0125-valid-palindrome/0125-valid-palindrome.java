class Solution {
    public boolean isPalindrome(String s) {
        String forward = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        // StringBuilder sb = new StringBuilder();
        // String backward = sb.append(forward).reverse().toString();
        // for(int i = 0; i < forward.length(); i++){
        //     if(forward.charAt(i) != backward.charAt(i)){
        //         return false;
        //     }
        // }
        // return true;
        for(int i = 0; i < forward.length() / 2; i++){
            if(forward.charAt(i) != forward.charAt(forward.length() - i - 1)){
                return false;
            }
        }
        return true;
    }
}