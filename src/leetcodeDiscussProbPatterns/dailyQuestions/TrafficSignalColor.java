package leetcodeDiscussProbPatterns.dailyQuestions;

public class TrafficSignalColor {
    public static void main(String[] args) {
        int timer = 60;
        System.out.println(trafficSignal(timer));
    }

    // Simulation

    /// Time complexity: O(1).
    ///
    /// We perform at most three constant-time comparisons.
    ///
    /// Space complexity: O(1).
    ///
    /// We use no extra data structures and only return a fixed-length string.
    static String trafficSignal(int timer) {
        if (timer == 0)
            return "Green";
        if (timer == 30)
            return "Orange";
        if (timer > 30 && timer <= 90)
            return "Red";
        return "Invalid";
    }
}
