package src.commands;

import src.cli.ArgsParser;

public class StatsCommand {

    public void run(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: stats <ints...>");
            System.out.println("Example: stats 5 2 9 2 4");
            return;
        }

        int[] nums = ArgsParser.toIntArraySkipBad(args);
        if (nums.length == 0) {
            System.out.println("No valid integers provided.");
            return;
        }

        int min = nums[0];
        int max = nums[0];
        long sum = 0L;

        for (int n : nums) {
            if (n < min) min = n;
            if (n > max) max = n;
            sum += n;
        }

        double avg = sum * 1.0 / nums.length;
        System.out.println(
            "count=" + nums.length +
            " min=" + min +
            " max=" + max +
            " avg=" + String.format("%.2f", avg)
        );
    }
}
