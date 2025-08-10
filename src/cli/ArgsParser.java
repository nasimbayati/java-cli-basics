package src.cli;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArgsParser {

    public static String[] dropFirst(String[] args) {
        if (args.length <= 1) return new String[0];
        return Arrays.copyOfRange(args, 1, args.length);
    }

    public static int[] toIntArray(String[] args) {
        int[] nums = new int[args.length];
        for (int i = 0; i < args.length; i++) {
            try {
                nums[i] = Integer.parseInt(args[i]);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number: " + args[i]);
                nums[i] = 0; // default to 0
            }
        }
        return nums;
    }

    /** Returns only valid ints; invalid tokens are skipped. */
    public static int[] toIntArraySkipBad(String[] args) {
        List<Integer> out = new ArrayList<>();
        for (String s : args) {
            try {
                out.add(Integer.parseInt(s));
            } catch (NumberFormatException e) {
                System.out.println("Skipping invalid number: " + s);
            }
        }
        int[] a = new int[out.size()];
        for (int i = 0; i < out.size(); i++) a[i] = out.get(i);
        return a;
    }
}
