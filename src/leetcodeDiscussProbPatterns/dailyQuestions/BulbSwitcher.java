package leetcodeDiscussProbPatterns.dailyQuestions;

public class BulbSwitcher {
    public static void main(String[] args) {
        int n = 3;
        System.out.println(bulbSwitch(n));
    }

    // Math

    /// Here, n is the number of bulbs and rounds.
    ///
    /// Time complexity: O(1)
    ///
    /// In general, the fast inverse square root algorithm is used to compute the square root of a number (which is typically represented using 32 bits) in most programming languages. The algorithm performs a series of bitwise and floating-point operations on the input value to compute an approximation of the inverse square root. The number of operations performed by the algorithm is fixed and does not depend on the input size. Thus, it makes each call to this method an O(1) time operation.
    ///
    ///
    /// Note: If we want to compute the square root of large numbers (e.g: 10^10000), it would be impractical to use the fast inverse square root algorithm. The fast inverse square root algorithm is designed to compute an approximation of the inverse square root of a 32-bit floating-point number, and it may not be accurate enough for very large numbers.
    ///
    /// Instead, the languages would need to use a different algorithm that is capable of handling very large numbers with high precision. The Newton-Raphson and Babylonina methods are such algorithms that can be used to compute the square root of large numbers with high precision in nearly log-linear time (also called linearithmic time) O(dlogd), where d is the number of digits of the input number.
    ///
    /// Space complexity: O(1)
    ///
    /// The implementation of the sqrt method doesn't use any additional space.
    static int bulbSwitch(int n) {
        return (int) Math.sqrt(n);
    }
}
