//LEETCODE problem : 9

//Approach: Number Reversal using % and /.

// Logic
//1. If number is negative, return false.
//2.Store the original number.
//3.Initialize reverse = 0.
//4.Extract the last digit using x % 10.
//5.Add the digit to reverse using reverse * 10 + digit.
//6.Remove the last digit using x / 10.
//7.Repeat until x becomes 0.
//8.Compare reverse with original.
//9.If equal, return true; otherwise, false.

//Time Complexity: O(log₁₀ n)
//Space Complexity: O(1)

//CODE
class Solution {
    public boolean isPalindrome(int x) {

        if (x < 0) {
            return false;
        }

        int original = x;
        long reverse = 0;

        while (x > 0) {
            int digit = x % 10;
            reverse = reverse * 10 + digit;
            x = x / 10;
        }

        return reverse == original;
    }
}
