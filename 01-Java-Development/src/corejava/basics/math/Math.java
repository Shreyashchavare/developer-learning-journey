package corejava.basics.math;

//given an integer n. You need to return the number of digits in the number.

// The number will have no leading zeroes, except when the number is 0 itself.
// Example 1:

// Input: n = 4

// Output: 1

// Explanation: There is only 1 digit in 4.
// Example 2:

// Input: n = 14

// Output: 2

// Explanation: There are 2 digits in 14.

// class Solution {
//     public int countDigit(int n) {
//         int result = 0;
//         while(n != 0) {
//             n /= 10;
//             result++;
//         }
//         return result;
//     }
// }


// 950. Count number of odd digits in a number

// You are given an integer n. You need to return the number of odd digits present in the number.

// The number will have no leading zeroes, except when the number is 0 itself.
// Example 1:

// Input: n = 5

// Output: 1

// Explanation: 5 is an odd digit.
// Example 2:

// Input: n = 25

// Output: 1

// Explanation: The only odd digit in 25 is 5.
// class Solution {
//     public int countOddDigit(int n) {
//         int result = 0;
//         while(n != 0) {
//             int digit = n % 10;
//             n /= 10;
//             if(digit % 2 != 0) {
//                 result++;
//             }
//         }
//         return result;
//     }
// }

// Largest Digit in a Number
// class Solution {
//     public int LargestDigit(int n) {
//         int result = 0;
//         while(n != 0) {
//             int digit = n % 10;
//             n /= 10;
//             if(digit > result) {
//                 result = digit;
//             }
//         }
//         return result;
//     }
// }
// Factorial of a Number
// class Solution {
//     public int Factorial(int n) {
//         int result = 1;
//         for(int i = 1; i <= n; i++) {
//             result *= i;
//         }
//         return result;
//     }
// }
// Armstrong Number
// class Solution {
//     public boolean isArmstrong(int n) {
//         int originalNumber = n;
//         int sum = 0;
//         int numberOfDigits = String.valueOf(n).length();
//         while (n != 0) {
//             int digit = n % 10;
//             sum += (int) java.lang.Math.pow(digit, numberOfDigits);
//             n /= 10;
//         }
//         return sum == originalNumber;
//     }
// }
// Perfect Number= A perfect number is a number whose
//  proper divisors 
// (excluding the number itself) add up to the number itself.
// class Solution {
//     public boolean isPerfect(int n) {
//         int temp = n;
//         for(int i = 1; i <= n / 2; i++) {
//             if(n % i == 0) {
//                 temp -= i;
//             }
//         }
//         return temp == 0;
//     }
// }
//Prime Number 
class Solution {
    public boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Solution solution = new Solution();
        int n1 = 2;
        boolean result1 = solution.isPrime(n1);
        System.out.println("Is " + n1 + " a prime number? " + result1);

        int n2 = 7;
        boolean result2 = solution.isPrime(n2);
        System.out.println("Is " + n2 + " a prime number? " + result2);
    }
}
