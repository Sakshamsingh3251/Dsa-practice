class Solution {
    public String[] assignUmbrella(int[] rain) {
        int n = rain.length;
        String[] ans = new String[n];
        int alice = 0;
        int bob = 0;

        for(int i = 0 ; i < n ; i++){
            //agar baris nhi hogi;
            if(rain[i] == 0){
                ans[i] = "None";
            }
            //agar dono ko chata chahiye tab ke liye
            else if(i < rain.length - 1 && rain[i+1] == 1){
                if(alice <= bob){
                    ans[i] = "Alice";
                    alice++;
                }
                else{
                    ans[i] = "Bob";
                    bob++;
                }
            }
            //agar bas bob ko chahiye
            else{
                ans[i] = "Bob";
                bob++;
            }
        }
        return ans;
    }
}
