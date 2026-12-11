class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        // int left=0;
        // int right=0;//greedy+two pointer approach
        // boolean flag=false;
        // while(left<s.length() && right<t.length()){
        //     if(s.charAt(left)==t.charAt(right)){
        //         left++;
        //         right++;
        //     }
        //     else if(!flag){
        //         flag=true;
        //         left++;
        //         right++;
        //     }
        //     else{
        //         right++;
        //     }
        // }
        // //  -->    for(int i=0;i<t.length();i++){
        // //     if(left<s.length()&& s.charAt(left)==t.charAt(i))left++;
        // //     if(right<s.length() && s.charAt(right)==t.charAt(i))right++;
        // // }                                                            -->two pointer approach tc o(n+m)
        // return left==s.length()&& right==t.length();
        int dp0 = 0;
        int dp1 = 0;

        for (int j = 0; j < t.length(); j++) {

            int new0 = dp0;
            int new1 = dp1;

            if (dp0 < s.length() && s.charAt(dp0) == t.charAt(j)) {
                new0 = dp0 + 1;
            }

            if (dp1 < s.length() && s.charAt(dp1) == t.charAt(j)) {
                new1 = Math.max(new1, dp1 + 1);
            }

            if (dp0 < s.length()) {
                new1 = Math.max(new1, dp0 + 1);
            }

            dp0 = new0;
            dp1 = new1;
        }

        return dp1 == s.length() || dp0 == s.length();
    }
}