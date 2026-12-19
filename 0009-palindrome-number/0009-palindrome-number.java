class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0) {
            return false;
        }
        int p = 0;
        int y = x;

        while (y > 0) {
            int r = y % 10;
            p = p * 10 + r;
            y /= 10;
        }
        if (p == x) {
            return true;
        } else {
            return false;
        }

    }
}

// class Solution {
//     public boolean isPalindrome(int x) {
//         if(x<0){
//             return false;
//         }
//         int n =  x;
//         int revNum = 0; 
//         while(n>0){
//             int d = n%10;
//             revNum = revNum*10 +d ;
//             n = n/10 ;
//         }
//         if(revNum == x ){
//             return true;
//         }
//         else{
//             return false;
//         }
//     }
// }